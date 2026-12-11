package ma.est.location.web.commande;

public class ClientEnregistrerCommande implements Commande {

    private final ClientService clientService;

    public ClientEnregistrerCommande(ClientService clientService) {
        this.clientService = clientService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        Client client = new Client();
        client.setId(Parametres.entier(requete, "id"));
        client.setNom(Parametres.texte(requete, "nom"));
        client.setPrenom(Parametres.texte(requete, "prenom"));
        client.setCin(Parametres.texte(requete, "cin"));
        client.setNumeroPermis(Parametres.texte(requete, "numeroPermis"));
        client.setTelephone(Parametres.texte(requete, "telephone"));
        client.setEmail(Parametres.texte(requete, "email"));
        client.setAdresse(Parametres.texte(requete, "adresse"));
        try {
            clientService.enregistrer(client);
        } catch (ValidationException e) {
            requete.setAttribute("client", client);
            requete.setAttribute("erreurs", e.getErreurs());
            return "clients/formulaire";
        }
        MessagesFlash.succes(requete, "Le client a été enregistré.");
        return Commande.rediriger("/clients");
    }
}