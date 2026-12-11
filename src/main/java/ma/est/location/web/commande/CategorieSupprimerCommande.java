package ma.est.location.web.commande;

public class CategorieSupprimerCommande implements Commande {

    private final CategorieService categorieService;

    public CategorieSupprimerCommande(CategorieService categorieService) {
        this.categorieService = categorieService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        try {
            categorieService.supprimer(Parametres.entier(requete, "id"));
            MessagesFlash.succes(requete, "La catégorie a été supprimée.");
        } catch (RegleMetierException e) {
            MessagesFlash.erreur(requete, e.getMessage());
        }
        return Commande.rediriger("/categories");
    }
}