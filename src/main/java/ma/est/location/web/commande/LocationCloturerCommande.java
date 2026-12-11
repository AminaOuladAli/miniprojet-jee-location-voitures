package ma.est.location.web.commande;

public class LocationCloturerCommande implements Commande {

    private final LocationService locationService;

    public LocationCloturerCommande(LocationService locationService) {
        this.locationService = locationService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        try {
            locationService.cloturer(Parametres.entier(requete, "id"),
                    Parametres.entierOuNull(requete, "kilometrageRetour"));
            MessagesFlash.succes(requete, "La location a été clôturée.");
        } catch (ValidationException e) {
            MessagesFlash.erreur(requete, e.getPremierMessage());
        } catch (RegleMetierException e) {
            MessagesFlash.erreur(requete, e.getMessage());
        }
        return Commande.rediriger("/locations");
    }
}