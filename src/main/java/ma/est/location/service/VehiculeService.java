package ma.est.location.service;

public interface VehiculeService {

    List<Vehicule> rechercher(CritereVehicule critere);

    Optional<Vehicule> trouver(int id);

    void enregistrer(Vehicule vehicule);

    void supprimer(int id);
}