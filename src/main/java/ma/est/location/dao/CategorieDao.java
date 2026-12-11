package ma.est.location.dao;

public interface CategorieDao {

    List<Categorie> trouverTous();

    Optional<Categorie> trouverParId(int id);

    boolean existeLibelle(String libelle, int idExclu);

    int compterVehicules(int id);

    void inserer(Categorie categorie);

    void modifier(Categorie categorie);

    void supprimer(int id);
}