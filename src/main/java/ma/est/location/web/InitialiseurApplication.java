package ma.est.location.web;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import java.util.HashMap;
import java.util.Map;
import ma.est.location.dao.CategorieDao;
import ma.est.location.dao.CategorieDaoJdbc;
import ma.est.location.service.CategorieService;
import ma.est.location.service.CategorieServiceImpl;
import ma.est.location.util.Configuration;
import ma.est.location.util.SourceDeDonnees;
import ma.est.location.web.Commande.CategorieListeCommande;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@WebListener
public class InitialiseurApplication implements ServletContextListener {

    public static final String ATTRIBUT_ROUTES = "routes";

    private static final Logger JOURNAL = LoggerFactory.getLogger(InitialiseurApplication.class);

    private HikariDataSource sourceDeDonnees;

    @Override
    public void contextInitialized(ServletContextEvent evenement) {
        sourceDeDonnees = SourceDeDonnees.creer(Configuration.chargerBaseDeDonnees());

        CategorieDao categorieDao = new CategorieDaoJdbc(sourceDeDonnees);
        CategorieService categorieService = new CategorieServiceImpl(categorieDao);

        Map<String, Commande> routes = new HashMap<>();
        routes.put("GET /", (requete, reponse) -> Commande.rediriger("/dashboard"));
        routes.put("GET /dashboard", (requete, reponse) -> "dashboard");
        routes.put("GET /categories", new CategorieListeCommande(categorieService));

        evenement.getServletContext().setAttribute(ATTRIBUT_ROUTES, routes);
        JOURNAL.info("Application initialisée : {} routes enregistrées", routes.size());
    }

    @Override
    public void contextDestroyed(ServletContextEvent evenement) {
        if (sourceDeDonnees != null) {
            sourceDeDonnees.close();
            JOURNAL.info("Pool de connexions fermé");
        }
    }
}
