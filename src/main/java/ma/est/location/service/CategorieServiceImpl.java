package ma.est.location.service;

import java.util.List;
import ma.est.location.dao.CategorieDao;
import ma.est.location.model.Categorie;

public class CategorieServiceImpl implements CategorieService {

    private final CategorieDao categorieDao;

    public CategorieServiceImpl(CategorieDao categorieDao) {
        this.categorieDao = categorieDao;
    }

    @Override
    public List<Categorie> lister() {
        return categorieDao.trouverTous();
    }
}