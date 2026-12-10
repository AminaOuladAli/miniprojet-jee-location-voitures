package ma.est.location.web;

@WebFilter("/app/*")
public class FiltreAuthentification implements Filter {

    private static final String CHEMIN_CONNEXION = "/login";

    @Override
    public void doFilter(ServletRequest requete, ServletResponse reponse, FilterChain chaine)
            throws IOException, ServletException {
        HttpServletRequest requeteHttp = (HttpServletRequest) requete;
        HttpServletResponse reponseHttp = (HttpServletResponse) reponse;

        boolean connecte = SessionUtilisateur.courant(requeteHttp) != null;
        if (connecte || CHEMIN_CONNEXION.equals(requeteHttp.getPathInfo())) {
            reponseHttp.setHeader("Cache-Control", "no-store");
            chaine.doFilter(requete, reponse);
        } else {
            reponseHttp.sendRedirect(requeteHttp.getContextPath() + "/app" + CHEMIN_CONNEXION);
        }
    }
}