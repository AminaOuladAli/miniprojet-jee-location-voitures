package ma.est.location.dao;

public interface LocationDao {

    List<Location> trouverTous(StatutLocation statut);

    List<Location> trouverParClient(int idClient);

    Optional<Location> trouverParId(int id);

    Optional<Location> trouverChevauchement(int idVehicule, LocalDate debut, LocalDate fin, int idLocationExclue);

    void inserer(Location location);

    void modifier(Location location);

    int changerStatut(int id, StatutLocation nouveau, StatutLocation attendu);
}