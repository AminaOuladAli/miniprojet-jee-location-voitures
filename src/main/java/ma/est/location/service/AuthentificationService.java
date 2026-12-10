package ma.est.location.service;

public interface AuthentificationService {

    Optional<Utilisateur> authentifier(String nomUtilisateur, String motDePasse);
}