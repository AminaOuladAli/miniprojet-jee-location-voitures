package ma.est.location.web.commande;

public class ConnexionTraiterCommande implements Commande {

    private final AuthentificationService authentificationService;

    public ConnexionTraiterCommande(AuthentificationService authentificationService) {
        this.authentificationService = authentificationService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        String nomUtilisateur = Parametres.texte(requete, "nomUtilisateur");
        String motDePasse = requete.getParameter("motDePasse");

        Optional<Utilisateur> utilisateur = authentificationService.authentifier(nomUtilisateur, motDePasse);
        if (utilisateur.isEmpty()) {
            requete.setAttribute("nomUtilisateur", nomUtilisateur);
            requete.setAttribute(MessagesFlash.ERREUR, "Nom d'utilisateur ou mot de passe incorrect.");
            return "connexion";
        }
        SessionUtilisateur.ouvrir(requete, utilisateur.get());
        return Commande.rediriger("/dashboard");
    }
}