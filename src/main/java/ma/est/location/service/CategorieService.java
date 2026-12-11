package ma.est.location.service;

public interface CategorieService {

    List<Categorie> lister();

    Optional<Categorie> trouver(int id);

    void enregistrer(Categorie categorie);

    void supprimer(int id);
}