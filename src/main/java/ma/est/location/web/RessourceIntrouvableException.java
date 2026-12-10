package ma.est.location.web;

public class RessourceIntrouvableException extends RuntimeException {

    public RessourceIntrouvableException() {
        super("Ressource introuvable");
    }
}