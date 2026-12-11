package ma.est.location.web.commande;

public class LocationAnnulerCommande implements Commande {

    private final LocationService locationService;

    public LocationAnnulerCommande(LocationService locationService) {
        this.locationService = locationService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        try {
            locationService.annuler(Parametres.entier(requete, "id"));
            MessagesFlash.succes(requete, "La location a été annulée.");
        } catch (RegleMetierException e) {
            MessagesFlash.erreur(requete, e.getMessage());
        }
        return Commande.rediriger("/locations");
    }
}