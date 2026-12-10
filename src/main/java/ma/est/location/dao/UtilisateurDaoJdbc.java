package ma.est.location.dao;

public class UtilisateurDaoJdbc extends DaoJdbc implements UtilisateurDao {

    private static final String SQL_PAR_NOM =
            "SELECT id_utilisateur, nom_utilisateur, mot_de_passe, role "
            + "FROM utilisateur WHERE nom_utilisateur = ?";

    public UtilisateurDaoJdbc(DataSource sourceDeDonnees) {
        super(sourceDeDonnees);
    }

    @Override
    public Optional<Utilisateur> trouverParNomUtilisateur(String nomUtilisateur) {
        return trouver(SQL_PAR_NOM, resultat -> new Utilisateur(
                resultat.getInt("id_utilisateur"),
                resultat.getString("nom_utilisateur"),
                resultat.getString("mot_de_passe"),
                Role.valueOf(resultat.getString("role"))), nomUtilisateur);
    }
}