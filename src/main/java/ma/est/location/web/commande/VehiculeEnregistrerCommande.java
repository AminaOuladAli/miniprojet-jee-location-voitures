package ma.est.location.web.commande;

public class VehiculeEnregistrerCommande implements Commande {

    private final VehiculeService vehiculeService;
    private final CategorieService categorieService;

    public VehiculeEnregistrerCommande(VehiculeService vehiculeService, CategorieService categorieService) {
        this.vehiculeService = vehiculeService;
        this.categorieService = categorieService;
    }

    @Override
    public String executer(HttpServletRequest requete, HttpServletResponse reponse) {
        Vehicule vehicule = new Vehicule();
        vehicule.setId(Parametres.entier(requete, "id"));
        vehicule.setImmatriculation(Parametres.texte(requete, "immatriculation"));
        vehicule.setMarque(Parametres.texte(requete, "marque"));
        vehicule.setModele(Parametres.texte(requete, "modele"));
        vehicule.setAnnee(Parametres.entierOuNull(requete, "annee"));
        vehicule.setCarburant(Parametres.enumerationOuNull(requete, "carburant", Carburant.class));
        vehicule.setKilometrage(Parametres.entierOuNull(requete, "kilometrage"));
        vehicule.setPrixJour(Parametres.decimalOuNull(requete, "prixJour"));
        vehicule.setStatut(Parametres.enumerationOuNull(requete, "statut", StatutVehicule.class));
        vehicule.setIdCategorie(Parametres.entierOuNull(requete, "idCategorie"));
        try {
            vehiculeService.enregistrer(vehicule);
        } catch (ValidationException e) {
            requete.setAttribute("vehicule", vehicule);
            requete.setAttribute("erreurs", e.getErreurs());
            ListesVehicule.preparer(requete, categorieService);
            return "vehicules/formulaire";
        }
        MessagesFlash.succes(requete, "Le véhicule a été enregistré.");
        return Commande.rediriger("/vehicules");
    }
}