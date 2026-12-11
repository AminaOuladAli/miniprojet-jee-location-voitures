package ma.est.location.service;

public class LocationServiceImpl implements LocationService {

    private static final int DUREE_MAX_JOURS = 365;
    private static final DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final LocationDao locationDao;
    private final VehiculeDao vehiculeDao;
    private final ClientDao clientDao;
    private final GestionnaireTransaction transaction;

    public LocationServiceImpl(LocationDao locationDao, VehiculeDao vehiculeDao, ClientDao clientDao,
                               GestionnaireTransaction transaction) {
        this.locationDao = locationDao;
        this.vehiculeDao = vehiculeDao;
        this.clientDao = clientDao;
        this.transaction = transaction;
    }

    @Override
    public List<Location> lister(StatutLocation statut) {
        return locationDao.trouverTous(statut);
    }

    @Override
    public List<Location> listerParClient(int idClient) {
        return locationDao.trouverParClient(idClient);
    }

    @Override
    public Location trouverModifiable(int id) {
        Location location = charger(id);
        exigerEnCours(location, "modifiée");
        return location;
    }

    @Override
    public void enregistrer(Location location) {
        LocalDate debutInitial = location.getId() == 0
                ? null
                : trouverModifiable(location.getId()).getDateDebut();
        verifierSaisie(location, debutInitial);

        transaction.executer(() -> {
            Vehicule vehicule = vehiculeDao.verrouillerParId(location.getIdVehicule())
                    .orElseThrow(() -> new ValidationException("idVehicule", "Le véhicule choisi n'existe pas."));

            if (vehicule.getStatut() == StatutVehicule.MAINTENANCE) {
                throw new ValidationException("idVehicule",
                        "Ce véhicule est en maintenance : il ne peut pas être loué.");
            }

            locationDao.trouverChevauchement(vehicule.getId(), location.getDateDebut(),
                            location.getDateFin(), location.getId())
                    .ifPresent(autre -> {
                        throw new ValidationException("dateDebut", "Ce véhicule est déjà loué du "
                                + autre.getDateDebut().format(FORMAT_DATE) + " au "
                                + autre.getDateFin().format(FORMAT_DATE) + " : choisissez d'autres dates.");
                    });

            location.setPrixTotal(calculerPrix(vehicule.getPrixJour(),
                    location.getDateDebut(), location.getDateFin()));

            if (location.getId() == 0) {
                locationDao.inserer(location);
            } else {
                locationDao.modifier(location);
            }
        });
    }

    @Override
    public void cloturer(int id, Integer kilometrageRetour) {
        transaction.executer(() -> {
            Location location = charger(id);
            exigerEnCours(location, "clôturée");
            Vehicule vehicule = vehiculeDao.verrouillerParId(location.getIdVehicule())
                    .orElseThrow(() -> new RegleMetierException("Le véhicule de cette location n'existe plus."));

            Validateur validateur = new Validateur();
            validateur.entierEntre("kilometrageRetour", "Le kilométrage de retour", kilometrageRetour,
                    vehicule.getKilometrage(), Vehicule.KILOMETRAGE_MAX);
            validateur.verifier();

            passerAuStatut(id, StatutLocation.TERMINEE);
            vehiculeDao.modifierKilometrage(vehicule.getId(), kilometrageRetour);
        });
    }

    @Override
    public void annuler(int id) {
        exigerEnCours(charger(id), "annulée");
        passerAuStatut(id, StatutLocation.ANNULEE);
    }

    private Location charger(int id) {
        return locationDao.trouverParId(id)
                .orElseThrow(() -> new RegleMetierException("Cette location n'existe pas."));
    }

    private void exigerEnCours(Location location, String action) {
        if (!location.isEnCours()) {
            throw new RegleMetierException("Seule une location en cours peut être " + action + ".");
        }
    }

    private void passerAuStatut(int id, StatutLocation nouveau) {
        if (locationDao.changerStatut(id, nouveau, StatutLocation.EN_COURS) == 0) {
            throw new RegleMetierException("Cette location vient d'être traitée par un autre utilisateur.");
        }
    }

    private void verifierSaisie(Location location, LocalDate debutInitial) {
        Validateur validateur = new Validateur();
        validateur.obligatoire("idClient", "Le client", location.getIdClient());
        validateur.obligatoire("idVehicule", "Le véhicule", location.getIdVehicule());
        validateur.obligatoire("dateDebut", "La date de début", location.getDateDebut());
        validateur.obligatoire("dateFin", "La date de fin", location.getDateFin());
        if (location.getIdClient() != null && clientDao.trouverParId(location.getIdClient()).isEmpty()) {
            validateur.ajouter("idClient", "Le client choisi n'existe pas.");
        }
        if (location.getDateDebut() != null && location.getDateFin() != null) {
            verifierPeriode(validateur, location.getDateDebut(), location.getDateFin(), debutInitial);
        }
        validateur.verifier();
    }

    private void verifierPeriode(Validateur validateur, LocalDate debut, LocalDate fin, LocalDate debutInitial) {
        if (fin.isBefore(debut)) {
            validateur.ajouter("dateFin",
                    "La date de fin doit être postérieure ou égale à la date de début.");
        } else if (nombreDeJours(debut, fin) > DUREE_MAX_JOURS) {
            validateur.ajouter("dateFin",
                    "La durée d'une location ne peut pas dépasser " + DUREE_MAX_JOURS + " jours.");
        }
        if (!debut.equals(debutInitial) && debut.isBefore(LocalDate.now())) {
            validateur.ajouter("dateDebut", "La date de début ne peut pas être dans le passé.");
        }
    }

    private static long nombreDeJours(LocalDate debut, LocalDate fin) {
        return ChronoUnit.DAYS.between(debut, fin) + 1;
    }

    private static BigDecimal calculerPrix(BigDecimal prixJour, LocalDate debut, LocalDate fin) {
        return prixJour.multiply(BigDecimal.valueOf(nombreDeJours(debut, fin)));
    }
}