package ma.est.location.web.commande;

public class VehiculeSupprimerCommande implements Commande {

    private final VehiculeService vehiculeService;

    public VehiculeSupprimerCommande(VehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        try {
            vehiculeService.supprimer(Parametres.entier(requete, "id"));
            MessagesFlash.succes(requete, "Le véhicule a été supprimé.");
        } catch (RegleMetierException e) {
            MessagesFlash.erreur(requete, e.getMessage());
        }
        return Commande.rediriger("/vehicules");
    }
}