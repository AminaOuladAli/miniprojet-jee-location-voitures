package ma.est.location.dao;

public class LocationDaoJdbc extends DaoJdbc implements LocationDao {

    private static final String SQL_SELECT =
            "SELECT l.id_location, l.date_debut, l.date_fin, l.prix_total, l.statut, "
            + "l.id_vehicule, l.id_client, l.id_utilisateur, "
            + "v.immatriculation, v.marque, v.modele, v.kilometrage, "
            + "c.nom AS nom_client, c.prenom AS prenom_client, u.nom_utilisateur "
            + "FROM location l "
            + "JOIN vehicule v ON v.id_vehicule = l.id_vehicule "
            + "JOIN client c ON c.id_client = l.id_client "
            + "JOIN utilisateur u ON u.id_utilisateur = l.id_utilisateur";
    private static final String ORDRE = " ORDER BY l.date_debut DESC, l.id_location DESC";
    private static final String SQL_TOUTES = SQL_SELECT + ORDRE;
    private static final String SQL_PAR_STATUT = SQL_SELECT + " WHERE l.statut = ?" + ORDRE;
    private static final String SQL_PAR_CLIENT = SQL_SELECT + " WHERE l.id_client = ?" + ORDRE;
    private static final String SQL_PAR_ID = SQL_SELECT + " WHERE l.id_location = ?";
    private static final String SQL_CHEVAUCHEMENT = SQL_SELECT
            + " WHERE l.id_vehicule = ? AND l.statut = ?"
            + " AND l.date_debut <= ? AND l.date_fin >= ? AND l.id_location <> ?"
            + " ORDER BY l.date_debut LIMIT 1";
    private static final String SQL_INSERER =
            "INSERT INTO location (date_debut, date_fin, prix_total, statut, id_vehicule, id_client, id_utilisateur) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";
    private static final String SQL_MODIFIER =
            "UPDATE location SET date_debut = ?, date_fin = ?, prix_total = ?, id_vehicule = ?, id_client = ? "
            + "WHERE id_location = ?";
    private static final String SQL_CHANGER_STATUT =
            "UPDATE location SET statut = ? WHERE id_location = ? AND statut = ?";

    public LocationDaoJdbc(DataSource sourceDeDonnees) {
        super(sourceDeDonnees);
    }

    @Override
    public List<Location> trouverTous(StatutLocation statut) {
        return statut == null
                ? lister(SQL_TOUTES, LocationDaoJdbc::convertir)
                : lister(SQL_PAR_STATUT, LocationDaoJdbc::convertir, statut.name());
    }

    @Override
    public List<Location> trouverParClient(int idClient) {
        return lister(SQL_PAR_CLIENT, LocationDaoJdbc::convertir, idClient);
    }

    @Override
    public Optional<Location> trouverParId(int id) {
        return trouver(SQL_PAR_ID, LocationDaoJdbc::convertir, id);
    }

    @Override
    public Optional<Location> trouverChevauchement(int idVehicule, LocalDate debut, LocalDate fin,
                                                   int idLocationExclue) {
        return trouver(SQL_CHEVAUCHEMENT, LocationDaoJdbc::convertir,
                idVehicule, StatutLocation.EN_COURS.name(), fin, debut, idLocationExclue);
    }

    @Override
    public void inserer(Location l) {
        executer(SQL_INSERER, l.getDateDebut(), l.getDateFin(), l.getPrixTotal(), l.getStatut().name(),
                l.getIdVehicule(), l.getIdClient(), l.getIdUtilisateur());
    }

    @Override
    public void modifier(Location l) {
        executer(SQL_MODIFIER, l.getDateDebut(), l.getDateFin(), l.getPrixTotal(),
                l.getIdVehicule(), l.getIdClient(), l.getId());
    }

    @Override
    public int changerStatut(int id, StatutLocation nouveau, StatutLocation attendu) {
        return executer(SQL_CHANGER_STATUT, nouveau.name(), id, attendu.name());
    }

    private static Location convertir(ResultSet resultat) throws SQLException {
        Location location = new Location();
        location.setId(resultat.getInt("id_location"));
        location.setDateDebut(resultat.getObject("date_debut", LocalDate.class));
        location.setDateFin(resultat.getObject("date_fin", LocalDate.class));
        location.setPrixTotal(resultat.getBigDecimal("prix_total"));
        location.setStatut(StatutLocation.valueOf(resultat.getString("statut")));
        location.setIdVehicule(resultat.getInt("id_vehicule"));
        location.setIdClient(resultat.getInt("id_client"));
        location.setIdUtilisateur(resultat.getInt("id_utilisateur"));
        location.setLibelleVehicule(resultat.getString("marque") + " " + resultat.getString("modele"));
        location.setImmatriculation(resultat.getString("immatriculation"));
        location.setKilometrageVehicule(resultat.getInt("kilometrage"));
        location.setNomClient(resultat.getString("nom_client") + " " + resultat.getString("prenom_client"));
        location.setNomUtilisateur(resultat.getString("nom_utilisateur"));
        return location;
    }
}