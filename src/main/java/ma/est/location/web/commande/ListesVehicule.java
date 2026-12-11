package ma.est.location.web.commande;

final class ListesVehicule {

    private ListesVehicule() {
    }

    static void preparer(HttpServletRequest requete, CategorieService categorieService) {
        requete.setAttribute("categories", categorieService.lister());
        requete.setAttribute("carburants", Carburant.values());
        requete.setAttribute("statuts", StatutVehicule.values());
    }
}