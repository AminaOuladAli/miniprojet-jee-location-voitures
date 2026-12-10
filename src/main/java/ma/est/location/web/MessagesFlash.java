package ma.est.location.web;

public final class MessagesFlash {

    public static final String SUCCES = "messageSucces";
    public static final String ERREUR = "messageErreur";
    public static final List<String> CLES = List.of(SUCCES, ERREUR);

    private MessagesFlash() {
    }

    public static void succes(HttpServletRequest requete, String message) {
        requete.getSession().setAttribute(SUCCES, message);
    }

    public static void erreur(HttpServletRequest requete, String message) {
        requete.getSession().setAttribute(ERREUR, message);
    }
}