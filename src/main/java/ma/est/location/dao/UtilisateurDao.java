package ma.est.location.dao;

public interface UtilisateurDao {

    Optional<Utilisateur> trouverParNomUtilisateur(String nomUtilisateur);
}