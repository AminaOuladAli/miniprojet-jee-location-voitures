package ma.est.location.web.commande;

public class VehiculeListeCommande implements Commande {

    private final VehiculeService vehiculeService;
    private final CategorieService categorieService;

    public VehiculeListeCommande(VehiculeService vehiculeService, CategorieService categorieService) {
        this.vehiculeService = vehiculeService;
        this.categorieService = categorieService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        CritereVehicule critere = new CritereVehicule();
        critere.setTexte(Parametres.texte(requete, "q"));
        critere.setIdCategorie(Parametres.entierOuNull(requete, "categorie"));
        critere.setStatut(Parametres.enumerationOuNull(requete, "statut", StatutVehicule.class));
        critere.setCarburant(Parametres.enumerationOuNull(requete, "carburant", Carburant.class));

        requete.setAttribute("critere", critere);
        requete.setAttribute("vehicules", vehiculeService.rechercher(critere));
        ListesVehicule.preparer(requete, categorieService);
        return "vehicules/liste";
    }
}