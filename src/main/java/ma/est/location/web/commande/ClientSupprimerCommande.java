package ma.est.location.web.commande;

public class ClientSupprimerCommande implements Commande {

    private final ClientService clientService;

    public ClientSupprimerCommande(ClientService clientService) {
        this.clientService = clientService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        try {
            clientService.supprimer(Parametres.entier(requete, "id"));
            MessagesFlash.succes(requete, "Le client a été supprimé.");
        } catch (RegleMetierException e) {
            MessagesFlash.erreur(requete, e.getMessage());
        }
        return Commande.rediriger("/clients");
    }
}