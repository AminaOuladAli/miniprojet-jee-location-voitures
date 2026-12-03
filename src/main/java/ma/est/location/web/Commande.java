package ma.est.location.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@FunctionalInterface
public interface Commande {

    String PREFIXE_REDIRECTION = "redirect:";

    /**
     * Retourne soit le nom d'une vue (ex. "categories/liste"),
     * soit une redirection construite avec {@link #rediriger(String)}.
     */
    String executer(HttpServletRequest requete, HttpServletResponse reponse);

    static String rediriger(String chemin) {
        return PREFIXE_REDIRECTION + chemin;
    }
}