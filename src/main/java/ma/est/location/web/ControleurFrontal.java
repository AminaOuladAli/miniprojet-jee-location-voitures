package ma.est.location.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@WebServlet(name = "ControleurFrontal", urlPatterns = "/app/*")
public class ControleurFrontal extends HttpServlet {

    private static final Logger JOURNAL = LoggerFactory.getLogger(ControleurFrontal.class);
    private static final String RACINE_APPLICATION = "/app";
    private static final String RACINE_VUES = "/WEB-INF/views/";
    private static final String[] MESSAGES_FLASH = {"messageSucces", "messageErreur"};

    private Map<String, Commande> routes;

    @Override
    @SuppressWarnings("unchecked")
    public void init() {
        routes = (Map<String, Commande>) getServletContext()
                .getAttribute(InitialiseurApplication.ATTRIBUT_ROUTES);
    }

    @Override
    protected void service(HttpServletRequest requete, HttpServletResponse reponse)
            throws ServletException, IOException {
        String chemin = requete.getPathInfo() == null ? "/" : requete.getPathInfo();
        Commande commande = routes.get(requete.getMethod() + " " + chemin);
        if (commande == null) {
            reponse.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        transfererMessagesFlash(requete);

        String resultat;
        try {
            resultat = commande.executer(requete, reponse);
        } catch (RuntimeException e) {
            JOURNAL.error("Erreur pendant {} {}", requete.getMethod(), chemin, e);
            reponse.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            return;
        }

        if (resultat.startsWith(Commande.PREFIXE_REDIRECTION)) {
            String cible = resultat.substring(Commande.PREFIXE_REDIRECTION.length());
            reponse.sendRedirect(requete.getContextPath() + RACINE_APPLICATION + cible);
        } else {
            requete.getRequestDispatcher(RACINE_VUES + resultat + ".jsp").forward(requete, reponse);
        }
    }

    private void transfererMessagesFlash(HttpServletRequest requete) {
        HttpSession session = requete.getSession(false);
        if (session == null) {
            return;
        }
        for (String cle : MESSAGES_FLASH) {
            Object message = session.getAttribute(cle);
            if (message != null) {
                requete.setAttribute(cle, message);
                session.removeAttribute(cle);
            }
        }
    }
}