package ma.est.location.web;

public final class Droits {

    private static final List<String> PREFIXES_ADMINISTRATEUR = List.of("/categories", "/utilisateurs");
    private static final String PREFIXE_VEHICULES = "/vehicules/";
    private static final String SUFFIXE_SUPPRESSION = "/supprimer";

    private Droits() {
    }

    public static boolean reserveAdministrateur(String chemin) {
        if (chemin == null) {
            return false;
        }
        return PREFIXES_ADMINISTRATEUR.stream().anyMatch(chemin::startsWith)
                || chemin.startsWith(PREFIXE_VEHICULES)
                || chemin.endsWith(SUFFIXE_SUPPRESSION);
    }
}