package ma.est.location.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;
import ma.est.location.model.Categorie;

public class CategorieDaoJdbc implements CategorieDao {

    private static final String SQL_TROUVER_TOUS =
            "SELECT id_categorie, libelle, prix_base_jour FROM categorie ORDER BY libelle";

    private final DataSource sourceDeDonnees;

    public CategorieDaoJdbc(DataSource sourceDeDonnees) {
        this.sourceDeDonnees = sourceDeDonnees;
    }

   
    public List<Categorie> trouverTous() {
        List<Categorie> categories = new ArrayList<>();
        try (Connection connexion = sourceDeDonnees.getConnection();
             PreparedStatement requete = connexion.prepareStatement(SQL_TROUVER_TOUS);
             ResultSet resultat = requete.executeQuery()) {
            while (resultat.next()) {
                categories.add(new Categorie(
                        resultat.getInt("id_categorie"),
                        resultat.getString("libelle"),
                        resultat.getBigDecimal("prix_base_jour")));
            }
        } catch (SQLException e) {
            throw new AccesDonneesException("Lecture des catégories impossible", e);
        }
        return categories;
    }
}