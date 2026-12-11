package ma.est.location.web.commande;

public class ClientFormulaireCommande implements Commande {

    private final ClientService clientService;

    public ClientFormulaireCommande(ClientService clientService) {
        this.clientService = clientService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        int id = Parametres.entier(requete, "id");
        Client client = id == 0
                ? new Client()
                : clientService.trouver(id).orElseThrow(RessourceIntrouvableException::new);
        requete.setAttribute("client", client);
        return "clients/formulaire";
    }
}