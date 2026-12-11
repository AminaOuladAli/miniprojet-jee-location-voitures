package ma.est.location.dao;

public class CategorieDaoJdbc extends DaoJdbc implements CategorieDao {

    private static final String SQL_SELECT =
            "SELECT id_categorie, libelle, prix_base_jour FROM categorie";
    private static final String SQL_TROUVER_TOUS = SQL_SELECT + " ORDER BY libelle";
    private static final String SQL_TROUVER_PAR_ID = SQL_SELECT + " WHERE id_categorie = ?";
    private static final String SQL_EXISTE_LIBELLE =
            "SELECT COUNT(*) FROM categorie WHERE libelle = ? AND id_categorie <> ?";
    private static final String SQL_COMPTER_VEHICULES =
            "SELECT COUNT(*) FROM vehicule WHERE id_categorie = ?";
    private static final String SQL_INSERER =
            "INSERT INTO categorie (libelle, prix_base_jour) VALUES (?, ?)";
    private static final String SQL_MODIFIER =
            "UPDATE categorie SET libelle = ?, prix_base_jour = ? WHERE id_categorie = ?";
    private static final String SQL_SUPPRIMER = "DELETE FROM categorie WHERE id_categorie = ?";

    public CategorieDaoJdbc(DataSource sourceDeDonnees) {
        super(sourceDeDonnees);
    }

    @Override
    public List<Categorie> trouverTous() {
        return lister(SQL_TROUVER_TOUS, CategorieDaoJdbc::convertir);
    }

    @Override
    public Optional<Categorie> trouverParId(int id) {
        return trouver(SQL_TROUVER_PAR_ID, CategorieDaoJdbc::convertir, id);
    }

    @Override
    public boolean existeLibelle(String libelle, int idExclu) {
        return existe(SQL_EXISTE_LIBELLE, libelle, idExclu);
    }

    @Override
    public int compterVehicules(int id) {
        return compter(SQL_COMPTER_VEHICULES, id);
    }

    @Override
    public void inserer(Categorie categorie) {
        executer(SQL_INSERER, categorie.getLibelle(), categorie.getPrixBaseJour());
    }

    @Override
    public void modifier(Categorie categorie) {
        executer(SQL_MODIFIER, categorie.getLibelle(), categorie.getPrixBaseJour(), categorie.getId());
    }

    @Override
    public void supprimer(int id) {
        executer(SQL_SUPPRIMER, id);
    }

    private static Categorie convertir(ResultSet resultat) throws SQLException {
        return new Categorie(
                resultat.getInt("id_categorie"),
                resultat.getString("libelle"),
                resultat.getBigDecimal("prix_base_jour"));
    }
}