package ma.est.location.util;

public class ValidationException extends RuntimeException {

    private final Map<String, String> erreurs;

    public ValidationException(Map<String, String> erreurs) {
        super("Données invalides");
        this.erreurs = new LinkedHashMap<>(erreurs);
    }

    public Map<String, String> getErreurs() {
        return erreurs;
    }
}