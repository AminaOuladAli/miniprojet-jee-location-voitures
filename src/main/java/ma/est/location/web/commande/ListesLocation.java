package ma.est.location.web.commande;

final class ListesLocation {

    private ListesLocation() {
    }

    static void preparer(HttpServletRequest requete, ClientService clientService,
                         VehiculeService vehiculeService) {
        requete.setAttribute("clients", clientService.lister());
        requete.setAttribute("vehicules", vehiculeService.rechercher(new CritereVehicule()));
    }
}