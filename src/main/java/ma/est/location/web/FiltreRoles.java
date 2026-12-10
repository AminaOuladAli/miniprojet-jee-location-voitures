package ma.est.location.web;

@WebFilter("/app/*")
public class FiltreRoles implements Filter {

    @Override
    public void doFilter(ServletRequest requete, ServletResponse reponse, FilterChain chaine)
            throws IOException, ServletException {
        HttpServletRequest requeteHttp = (HttpServletRequest) requete;
        Utilisateur utilisateur = SessionUtilisateur.courant(requeteHttp);

        boolean interdit = utilisateur != null
                && !utilisateur.isAdmin()
                && Droits.reserveAdministrateur(requeteHttp.getPathInfo());
        if (interdit) {
            ((HttpServletResponse) reponse).sendError(HttpServletResponse.SC_FORBIDDEN);
        } else {
            chaine.doFilter(requete, reponse);
        }
    }
}