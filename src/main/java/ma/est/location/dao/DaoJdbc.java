package ma.est.location.dao;

public abstract class DaoJdbc {

    @FunctionalInterface
    protected interface Convertisseur<T> {
        T convertir(ResultSet resultat) throws SQLException;
    }

    private final DataSource sourceDeDonnees;

    protected DaoJdbc(DataSource sourceDeDonnees) {
        this.sourceDeDonnees = sourceDeDonnees;
    }

    protected <T> List<T> lister(String sql, Convertisseur<T> convertisseur, Object... parametres) {
        try (Connection connexion = sourceDeDonnees.getConnection();
             PreparedStatement requete = connexion.prepareStatement(sql)) {
            renseigner(requete, parametres);
            try (ResultSet resultat = requete.executeQuery()) {
                List<T> elements = new ArrayList<>();
                while (resultat.next()) {
                    elements.add(convertisseur.convertir(resultat));
                }
                return elements;
            }
        } catch (SQLException e) {
            throw new AccesDonneesException("Échec de la requête : " + sql, e);
        }
    }

    protected <T> Optional<T> trouver(String sql, Convertisseur<T> convertisseur, Object... parametres) {
        return lister(sql, convertisseur, parametres).stream().findFirst();
    }

    protected int compter(String sql, Object... parametres) {
        return trouver(sql, resultat -> resultat.getInt(1), parametres).orElse(0);
    }

    protected boolean existe(String sql, Object... parametres) {
        return compter(sql, parametres) > 0;
    }

    protected void executer(String sql, Object... parametres) {
        try (Connection connexion = sourceDeDonnees.getConnection();
             PreparedStatement requete = connexion.prepareStatement(sql)) {
            renseigner(requete, parametres);
            requete.executeUpdate();
        } catch (SQLException e) {
            throw new AccesDonneesException("Échec de la requête : " + sql, e);
        }
    }

    private static void renseigner(PreparedStatement requete, Object[] parametres) throws SQLException {
        for (int i = 0; i < parametres.length; i++) {
            requete.setObject(i + 1, parametres[i]);
        }
    }
}