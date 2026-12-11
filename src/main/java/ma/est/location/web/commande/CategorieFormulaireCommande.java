package ma.est.location.web.commande;

public class CategorieFormulaireCommande implements Commande {

    private final CategorieService categorieService;

    public CategorieFormulaireCommande(CategorieService categorieService) {
        this.categorieService = categorieService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        int id = Parametres.entier(requete, "id");
        Categorie categorie = id == 0
                ? new Categorie()
                : categorieService.trouver(id).orElseThrow(RessourceIntrouvableException::new);
        requete.setAttribute("categorie", categorie);
        return "categories/formulaire";
    }
}
