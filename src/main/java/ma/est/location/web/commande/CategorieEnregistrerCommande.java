package ma.est.location.web.commande;

public class CategorieEnregistrerCommande implements Commande {

    private final CategorieService categorieService;

    public CategorieEnregistrerCommande(CategorieService categorieService) {
        this.categorieService = categorieService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        Categorie categorie = new Categorie(
                Parametres.entier(requete, "id"),
                Parametres.texte(requete, "libelle"),
                Parametres.decimalOuNull(requete, "prixBaseJour"));
        try {
            categorieService.enregistrer(categorie);
        } catch (ValidationException e) {
            requete.setAttribute("categorie", categorie);
            requete.setAttribute("erreurs", e.getErreurs());
            return "categories/formulaire";
        }
        MessagesFlash.succes(requete, "La catégorie a été enregistrée.");
        return Commande.rediriger("/categories");
    }
}