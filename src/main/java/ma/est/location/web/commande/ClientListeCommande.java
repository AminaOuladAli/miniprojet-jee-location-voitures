package ma.est.location.web.commande;

public class ClientListeCommande implements Commande {

    private final ClientService clientService;

    public ClientListeCommande(ClientService clientService) {
        this.clientService = clientService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        requete.setAttribute("clients", clientService.lister());
        return "clients/liste";
    }
}