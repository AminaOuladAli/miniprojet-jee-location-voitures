package ma.est.location.service;

public class VehiculeServiceImpl implements VehiculeService {

    private static final int ANNEE_MIN = 1990;
    private static final int KILOMETRAGE_MAX = 2_000_000;

    private final VehiculeDao vehiculeDao;
    private final CategorieService categorieService;

    public VehiculeServiceImpl(VehiculeDao vehiculeDao, CategorieService categorieService) {
        this.vehiculeDao = vehiculeDao;
        this.categorieService = categorieService;
    }

    @Override
    public List<Vehicule> rechercher(CritereVehicule critere) {
        return vehiculeDao.rechercher(critere);
    }

    @Override
    public Optional<Vehicule> trouver(int id) {
        return vehiculeDao.trouverParId(id);
    }

    @Override
    public void enregistrer(Vehicule vehicule) {
        Validateur validateur = new Validateur();
        validateur.texte("immatriculation", "L'immatriculation", vehicule.getImmatriculation(), 20);
        validateur.unicite("immatriculation", "L'immatriculation", vehicule.getImmatriculation(),
                immatriculation -> vehiculeDao.existeImmatriculation(immatriculation, vehicule.getId()));
        validateur.texte("marque", "La marque", vehicule.getMarque(), 50);
        validateur.texte("modele", "Le modèle", vehicule.getModele(), 50);
        validateur.entierEntre("annee", "L'année", vehicule.getAnnee(), ANNEE_MIN, Year.now().getValue());
        validateur.obligatoire("carburant", "Le carburant", vehicule.getCarburant());
        validateur.entierEntre("kilometrage", "Le kilométrage", vehicule.getKilometrage(), 0, KILOMETRAGE_MAX);
        validateur.montant("prixJour", "Le prix par jour", vehicule.getPrixJour(), false);
        validateur.obligatoire("statut", "Le statut", vehicule.getStatut());
        validateur.obligatoire("idCategorie", "La catégorie", vehicule.getIdCategorie());
        if (vehicule.getIdCategorie() != null && categorieService.trouver(vehicule.getIdCategorie()).isEmpty()) {
            validateur.ajouter("idCategorie", "La catégorie choisie n'existe pas.");
        }
        validateur.verifier();

        if (vehicule.getId() == 0) {
            vehiculeDao.inserer(vehicule);
        } else {
            vehiculeDao.modifier(vehicule);
        }
    }

    @Override
    public void supprimer(int id) {
        if (vehiculeDao.compterLocationsEnCours(id) > 0) {
            throw new RegleMetierException("Ce véhicule a des locations en cours : suppression impossible.");
        }
        if (vehiculeDao.compterLocations(id) > 0) {
            throw new RegleMetierException(
                    "Ce véhicule a un historique de locations : suppression impossible, l'historique est conservé.");
        }
        vehiculeDao.supprimer(id);
    }
}