package ma.est.location.dao;

public interface VehiculeDao {

    List<Vehicule> rechercher(CritereVehicule critere);

    Optional<Vehicule> trouverParId(int id);

    boolean existeImmatriculation(String immatriculation, int idExclu);

    int compterLocations(int id);

    void inserer(Vehicule vehicule);

    void modifier(Vehicule vehicule);

    void supprimer(int id);
    Optional<Vehicule> verrouillerParId(int id);

    void modifierKilometrage(int id, int kilometrage);

    int compterLocationsEnCours(int id);
}