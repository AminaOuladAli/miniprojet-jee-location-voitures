package ma.est.location.dao;

public interface ClientDao {

    List<Client> trouverTous();

    Optional<Client> trouverParId(int id);

    boolean existeCin(String cin, int idExclu);

    boolean existePermis(String numeroPermis, int idExclu);

    int compterLocations(int id);

    void inserer(Client client);

    void modifier(Client client);

    void supprimer(int id);
    int compterLocationsEnCours(int id);
}