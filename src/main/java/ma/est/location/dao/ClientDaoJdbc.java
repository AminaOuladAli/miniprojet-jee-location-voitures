package ma.est.location.dao;

public class ClientDaoJdbc extends DaoJdbc implements ClientDao {

    private static final String SQL_SELECT =
            "SELECT id_client, nom, prenom, cin, numero_permis, telephone, email, adresse FROM client";
    private static final String SQL_TROUVER_TOUS = SQL_SELECT + " ORDER BY nom, prenom";
    private static final String SQL_TROUVER_PAR_ID = SQL_SELECT + " WHERE id_client = ?";
    private static final String SQL_EXISTE_CIN =
            "SELECT COUNT(*) FROM client WHERE cin = ? AND id_client <> ?";
    private static final String SQL_EXISTE_PERMIS =
            "SELECT COUNT(*) FROM client WHERE numero_permis = ? AND id_client <> ?";
    private static final String SQL_COMPTER_LOCATIONS =
            "SELECT COUNT(*) FROM location WHERE id_client = ?";
    private static final String SQL_INSERER =
            "INSERT INTO client (nom, prenom, cin, numero_permis, telephone, email, adresse) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";
    private static final String SQL_MODIFIER =
            "UPDATE client SET nom = ?, prenom = ?, cin = ?, numero_permis = ?, telephone = ?, "
            + "email = ?, adresse = ? WHERE id_client = ?";
    private static final String SQL_SUPPRIMER = "DELETE FROM client WHERE id_client = ?";

    public ClientDaoJdbc(DataSource sourceDeDonnees) {
        super(sourceDeDonnees);
    }

    @Override
    public List<Client> trouverTous() {
        return lister(SQL_TROUVER_TOUS, ClientDaoJdbc::convertir);
    }
    private static final String SQL_COMPTER_LOCATIONS_EN_COURS =
            "SELECT COUNT(*) FROM location WHERE id_client = ? AND statut = ?";

    @Override
    public int compterLocationsEnCours(int id) {
        return compter(SQL_COMPTER_LOCATIONS_EN_COURS, id, StatutLocation.EN_COURS.name());
    }

    @Override
    public Optional<Client> trouverParId(int id) {
        return trouver(SQL_TROUVER_PAR_ID, ClientDaoJdbc::convertir, id);
    }

    @Override
    public boolean existeCin(String cin, int idExclu) {
        return existe(SQL_EXISTE_CIN, cin, idExclu);
    }

    @Override
    public boolean existePermis(String numeroPermis, int idExclu) {
        return existe(SQL_EXISTE_PERMIS, numeroPermis, idExclu);
    }

    @Override
    public int compterLocations(int id) {
        return compter(SQL_COMPTER_LOCATIONS, id);
    }

    @Override
    public void inserer(Client c) {
        executer(SQL_INSERER, c.getNom(), c.getPrenom(), c.getCin(), c.getNumeroPermis(),
                c.getTelephone(), c.getEmail(), c.getAdresse());
    }

    @Override
    public void modifier(Client c) {
        executer(SQL_MODIFIER, c.getNom(), c.getPrenom(), c.getCin(), c.getNumeroPermis(),
                c.getTelephone(), c.getEmail(), c.getAdresse(), c.getId());
    }

    @Override
    public void supprimer(int id) {
        executer(SQL_SUPPRIMER, id);
    }

    private static Client convertir(ResultSet resultat) throws SQLException {
        Client client = new Client();
        client.setId(resultat.getInt("id_client"));
        client.setNom(resultat.getString("nom"));
        client.setPrenom(resultat.getString("prenom"));
        client.setCin(resultat.getString("cin"));
        client.setNumeroPermis(resultat.getString("numero_permis"));
        client.setTelephone(resultat.getString("telephone"));
        client.setEmail(resultat.getString("email"));
        client.setAdresse(resultat.getString("adresse"));
        return client;
    }
}