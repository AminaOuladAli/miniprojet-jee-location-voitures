package ma.est.location.web.commande;

public class ClientFicheCommande implements Commande {

    private final ClientService clientService;
    private final LocationService locationService;

    public ClientFicheCommande(ClientService clientService, LocationService locationService) {
        this.clientService = clientService;
        this.locationService = locationService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        int id = Parametres.entier(requete, "id");
        Client client = clientService.trouver(id).orElseThrow(RessourceIntrouvableException::new);
        requete.setAttribute("client", client);
        requete.setAttribute("locations", locationService.listerParClient(id));
        return "clients/fiche";
    }
}