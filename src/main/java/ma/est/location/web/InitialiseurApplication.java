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
        VehiculeDao vehiculeDao = new VehiculeDaoJdbc(sourceDeDonnees);
        VehiculeService vehiculeService = new VehiculeServiceImpl(vehiculeDao, categorieService);
        UtilisateurDao utilisateurDao = new UtilisateurDaoJdbc(sourceDeDonnees);
        AuthentificationService authentificationService = new AuthentificationServiceImpl(utilisateurDao);
        ClientDao clientDao = new ClientDaoJdbc(sourceDeDonnees);
        ClientService clientService = new ClientServiceImpl(clientDao);
        GestionnaireTransaction transaction = new GestionnaireTransactionJdbc(sourceDeDonnees);
        LocationDao locationDao = new LocationDaoJdbc(sourceDeDonnees);
        LocationService locationService =
                new LocationServiceImpl(locationDao, vehiculeDao, clientDao, transaction);

        Map<String, Commande> routes = new HashMap<>();
        routes.put("GET /", (requete, reponse) -> Commande.rediriger("/dashboard"));
        routes.put("GET /dashboard", (requete, reponse) -> "dashboard");
        routes.put("GET /categories", new CategorieListeCommande(categorieService));
        routes.put("GET /categories/formulaire", new CategorieFormulaireCommande(categorieService));
        routes.put("POST /categories/enregistrer", new CategorieEnregistrerCommande(categorieService));
        routes.put("POST /categories/supprimer", new CategorieSupprimerCommande(categorieService));
        routes.put("GET /login", new ConnexionAfficherCommande());
        routes.put("POST /login", new ConnexionTraiterCommande(authentificationService));
        routes.put("POST /logout", new DeconnexionCommande());
        routes.put("GET /vehicules", new VehiculeListeCommande(vehiculeService, categorieService));
        routes.put("GET /vehicules/formulaire", new VehiculeFormulaireCommande(vehiculeService, categorieService));
        routes.put("POST /vehicules/enregistrer", new VehiculeEnregistrerCommande(vehiculeService, categorieService));
        routes.put("POST /vehicules/supprimer", new VehiculeSupprimerCommande(vehiculeService));
        routes.put("GET /clients", new ClientListeCommande(clientService));
        routes.put("GET /clients/formulaire", new ClientFormulaireCommande(clientService));
        routes.put("POST /clients/enregistrer", new ClientEnregistrerCommande(clientService));
        routes.put("POST /clients/supprimer", new ClientSupprimerCommande(clientService));
        routes.put("GET /locations", new LocationListeCommande(locationService));
        routes.put("GET /locations/formulaire",
                new LocationFormulaireCommande(locationService, clientService, vehiculeService));
        routes.put("POST /locations/enregistrer",
                new LocationEnregistrerCommande(locationService, clientService, vehiculeService));
        routes.put("POST /locations/cloturer", new LocationCloturerCommande(locationService));
        routes.put("POST /locations/annuler", new LocationAnnulerCommande(locationService));
        routes.put("GET /clients/fiche", new ClientFicheCommande(clientService, locationService));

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
