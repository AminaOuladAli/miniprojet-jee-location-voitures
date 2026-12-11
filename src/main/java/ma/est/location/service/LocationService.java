package ma.est.location.service;

public interface LocationService {

    List<Location> lister(StatutLocation statut);

    List<Location> listerParClient(int idClient);

    Location trouverModifiable(int id);

    void enregistrer(Location location);

    void cloturer(int id, Integer kilometrageRetour);

    void annuler(int id);
}