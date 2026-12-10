package ma.est.location.web.commande;

public class DeconnexionCommande implements Commande {

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        SessionUtilisateur.fermer(requete);
        MessagesFlash.succes(requete, "Vous avez été déconnecté.");
        return Commande.rediriger("/login");
    }
}