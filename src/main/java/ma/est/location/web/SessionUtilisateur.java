package ma.est.location.web;

public final class SessionUtilisateur {

    public static final String ATTRIBUT = "utilisateur";

    private SessionUtilisateur() {
    }

    public static Utilisateur courant(HttpServletRequest requete) {
        HttpSession session = requete.getSession(false);
        return session == null ? null : (Utilisateur) session.getAttribute(ATTRIBUT);
    }

    public static void ouvrir(HttpServletRequest requete, Utilisateur utilisateur) {
        HttpSession session = requete.getSession(true);
        requete.changeSessionId();
        session.setAttribute(ATTRIBUT, utilisateur);
    }

    public static void fermer(HttpServletRequest requete) {
        HttpSession session = requete.getSession(false);
        if (session != null) {
            session.invalidate();
        }
    }
}