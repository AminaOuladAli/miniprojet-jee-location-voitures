package ma.est.location.util;

public class Validateur {

    private static final Pattern EMAIL = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
    private static final Pattern TELEPHONE = Pattern.compile("^\\+?[0-9 .-]{8,20}$");
    private static final BigDecimal MONTANT_MAX = new BigDecimal("999999.99");

    private final Map<String, String> erreurs = new LinkedHashMap<>();

    public void texte(String champ, String nom, String valeur, int longueurMax) {
        if (valeur == null) {
            ajouter(champ, nom + " est obligatoire.");
        } else {
            longueur(champ, nom, valeur, longueurMax);
        }
    }

    public void texteFacultatif(String champ, String nom, String valeur, int longueurMax) {
        if (valeur != null) {
            longueur(champ, nom, valeur, longueurMax);
        }
    }

    public void email(String champ, String nom, String valeur) {
        if (valeur != null && !EMAIL.matcher(valeur).matches()) {
            ajouter(champ, nom + " n'est pas valide.");
        }
    }

    public void telephone(String champ, String nom, String valeur) {
        if (valeur != null && !TELEPHONE.matcher(valeur).matches()) {
            ajouter(champ, nom + " n'est pas valide.");
        }
    }

    public void obligatoire(String champ, String nom, Object valeur) {
        if (valeur == null) {
            ajouter(champ, nom + " est obligatoire.");
        }
    }

    public void entierEntre(String champ, String nom, Integer valeur, int min, int max) {
        if (valeur == null) {
            ajouter(champ, nom + " est obligatoire et doit être un nombre entier.");
        } else if (valeur < min || valeur > max) {
            ajouter(champ, nom + " doit être compris entre " + min + " et " + max + ".");
        }
    }

    public void montant(String champ, String nom, BigDecimal valeur, boolean zeroAutorise) {
        if (valeur == null) {
            ajouter(champ, nom + " est obligatoire et doit être un nombre.");
        } else if (valeur.signum() < 0 || (valeur.signum() == 0 && !zeroAutorise)) {
            ajouter(champ, zeroAutorise ? nom + " ne peut pas être négatif." : nom + " doit être supérieur à 0.");
        } else if (valeur.compareTo(MONTANT_MAX) > 0) {
            ajouter(champ, nom + " est trop élevé.");
        } else if (valeur.stripTrailingZeros().scale() > 2) {
            ajouter(champ, nom + " doit avoir 2 décimales au maximum.");
        }
    }

    public void unicite(String champ, String nom, String valeur, Predicate<String> dejaPris) {
        if (valeur != null && !erreurs.containsKey(champ) && dejaPris.test(valeur)) {
            ajouter(champ, nom + " existe déjà.");
        }
    }

    public void ajouter(String champ, String message) {
        erreurs.putIfAbsent(champ, message);
    }

    public void verifier() {
        if (!erreurs.isEmpty()) {
            throw new ValidationException(erreurs);
        }
    }

    private void longueur(String champ, String nom, String valeur, int longueurMax) {
        if (valeur.length() > longueurMax) {
            ajouter(champ, nom + " ne doit pas dépasser " + longueurMax + " caractères.");
        }
    }
}