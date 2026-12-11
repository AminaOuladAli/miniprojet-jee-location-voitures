package ma.est.location.service;

public class CategorieServiceImpl implements CategorieService {

    private static final int LIBELLE_MAX = 50;

    private final CategorieDao categorieDao;

    public CategorieServiceImpl(CategorieDao categorieDao) {
        this.categorieDao = categorieDao;
    }

    @Override
    public List<Categorie> lister() {
        return categorieDao.trouverTous();
    }

    @Override
    public Optional<Categorie> trouver(int id) {
        return categorieDao.trouverParId(id);
    }

    @Override
    public void enregistrer(Categorie categorie) {
        Validateur validateur = new Validateur();
        validateur.texte("libelle", "Le libellé", categorie.getLibelle(), LIBELLE_MAX);
        validateur.unicite("libelle", "Le libellé", categorie.getLibelle(),
                libelle -> categorieDao.existeLibelle(libelle, categorie.getId()));
        validateur.montant("prixBaseJour", "Le prix de base", categorie.getPrixBaseJour(), true);
        validateur.verifier();

        if (categorie.getId() == 0) {
            categorieDao.inserer(categorie);
        } else {
            categorieDao.modifier(categorie);
        }
    }

    @Override
    public void supprimer(int id) {
        if (categorieDao.compterVehicules(id) > 0) {
            throw new RegleMetierException("Cette catégorie contient des véhicules : suppression impossible.");
        }
        categorieDao.supprimer(id);
    }
}