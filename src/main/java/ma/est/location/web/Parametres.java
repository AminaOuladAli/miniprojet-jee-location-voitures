package ma.est.location.web;

public final class Parametres {

    private Parametres() {
    }

    public static String texte(HttpServletRequest requete, String nom) {
        String valeur = requete.getParameter(nom);
        return valeur == null || valeur.isBlank() ? null : valeur.trim();
    }

    public static Integer entierOuNull(HttpServletRequest requete, String nom) {
        String valeur = texte(requete, nom);
        if (valeur == null) {
            return null;
        }
        try {
            return Integer.valueOf(valeur);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static int entier(HttpServletRequest requete, String nom) {
        Integer valeur = entierOuNull(requete, nom);
        return valeur == null ? 0 : valeur;
    }

    public static BigDecimal decimalOuNull(HttpServletRequest requete, String nom) {
        String valeur = texte(requete, nom);
        if (valeur == null) {
            return null;
        }
        try {
            return new BigDecimal(valeur.replace(',', '.'));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static <E extends Enum<E>> E enumerationOuNull(HttpServletRequest requete, String nom, Class<E> type) {
        String valeur = texte(requete, nom);
        if (valeur == null) {
            return null;
        }
        try {
            return Enum.valueOf(type, valeur);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
    public static LocalDate dateOuNull(HttpServletRequest requete, String nom) {
        String valeur = texte(requete, nom);
        if (valeur == null) {
            return null;
        }
        try {
            return LocalDate.parse(valeur);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
}