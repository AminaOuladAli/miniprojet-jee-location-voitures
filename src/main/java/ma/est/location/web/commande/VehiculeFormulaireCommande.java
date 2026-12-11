package ma.est.location.web.commande;

public class VehiculeFormulaireCommande implements Commande {

    private final VehiculeService vehiculeService;
    private final CategorieService categorieService;

    public VehiculeFormulaireCommande(VehiculeService vehiculeService, CategorieService categorieService) {
        this.vehiculeService = vehiculeService;
        this.categorieService = categorieService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        int id = Parametres.entier(requete, "id");
        Vehicule vehicule = id == 0
                ? new Vehicule()
                : vehiculeService.trouver(id).orElseThrow(RessourceIntrouvableException::new);
        requete.setAttribute("vehicule", vehicule);
        ListesVehicule.preparer(requete, categorieService);
        return "vehicules/formulaire";
    }
}