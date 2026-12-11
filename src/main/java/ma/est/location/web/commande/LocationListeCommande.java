package ma.est.location.web.commande;

public class LocationListeCommande implements Commande {

    private final LocationService locationService;

    public LocationListeCommande(LocationService locationService) {
        this.locationService = locationService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        StatutLocation statut = Parametres.enumerationOuNull(requete, "statut", StatutLocation.class);
        requete.setAttribute("statutFiltre", statut);
        requete.setAttribute("statuts", StatutLocation.values());
        requete.setAttribute("locations", locationService.lister(statut));
        return "locations/liste";
    }
}