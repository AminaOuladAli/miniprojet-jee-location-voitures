package ma.est.location.web.commande;

public class ConnexionAfficherCommande implements Commande {

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        if (SessionUtilisateur.courant(requete) != null) {
            return Commande.rediriger("/dashboard");
        }
        return "connexion";
    }
}