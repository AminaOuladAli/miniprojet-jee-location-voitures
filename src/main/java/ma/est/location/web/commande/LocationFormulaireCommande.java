package ma.est.location.web.commande;

public class LocationFormulaireCommande implements Commande {

    private final LocationService locationService;
    private final ClientService clientService;
    private final VehiculeService vehiculeService;

    public LocationFormulaireCommande(LocationService locationService, ClientService clientService,
                                      VehiculeService vehiculeService) {
        this.locationService = locationService;
        this.clientService = clientService;
        this.vehiculeService = vehiculeService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        int id = Parametres.entier(requete, "id");
        Location location;
        if (id == 0) {
            location = new Location();
            location.setIdClient(Parametres.entierOuNull(requete, "idClient"));
            location.setIdVehicule(Parametres.entierOuNull(requete, "idVehicule"));
        } else {
            try {
                location = locationService.trouverModifiable(id);
            } catch (RegleMetierException e) {
                MessagesFlash.erreur(requete, e.getMessage());
                return Commande.rediriger("/locations");
            }
        }
        requete.setAttribute("location", location);
        ListesLocation.preparer(requete, clientService, vehiculeService);
        return "locations/formulaire";
    }
}