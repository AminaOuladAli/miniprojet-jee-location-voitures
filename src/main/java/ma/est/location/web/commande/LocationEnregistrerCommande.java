package ma.est.location.web.commande;

public class LocationEnregistrerCommande implements Commande {

    private final LocationService locationService;
    private final ClientService clientService;
    private final VehiculeService vehiculeService;

    public LocationEnregistrerCommande(LocationService locationService, ClientService clientService,
                                       VehiculeService vehiculeService) {
        this.locationService = locationService;
        this.clientService = clientService;
        this.vehiculeService = vehiculeService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        Location location = new Location();
        location.setId(Parametres.entier(requete, "id"));
        location.setIdClient(Parametres.entierOuNull(requete, "idClient"));
        location.setIdVehicule(Parametres.entierOuNull(requete, "idVehicule"));
        location.setDateDebut(Parametres.dateOuNull(requete, "dateDebut"));
        location.setDateFin(Parametres.dateOuNull(requete, "dateFin"));
        location.setIdUtilisateur(SessionUtilisateur.courant(requete).getId());
        try {
            locationService.enregistrer(location);
        } catch (ValidationException e) {
            requete.setAttribute("location", location);
            requete.setAttribute("erreurs", e.getErreurs());
            ListesLocation.preparer(requete, clientService, vehiculeService);
            return "locations/formulaire";
        } catch (RegleMetierException e) {
            MessagesFlash.erreur(requete, e.getMessage());
            return Commande.rediriger("/locations");
        }
        MessagesFlash.succes(requete, "La location a été enregistrée.");
        return Commande.rediriger("/locations");
    }
}