package ma.est.location.web.commande;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ma.est.location.service.CategorieService;
import ma.est.location.web.Commande;

public class CategorieListeCommande implements Commande {

    private final CategorieService categorieService;

    public CategorieListeCommande(CategorieService categorieService) {
        this.categorieService = categorieService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        requete.setAttribute("categories", categorieService.lister());
        return "categories/liste";
    }
}