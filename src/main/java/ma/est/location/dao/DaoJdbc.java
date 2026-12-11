package ma.est.location.dao;

public abstract class DaoJdbc {

    @FunctionalInterface
    protected interface Convertisseur<T> {
        T convertir(ResultSet resultat) throws SQLException;
    }

    @FunctionalInterface
    private interface TravailSql<T> {
        T executer(Connection connexion) throws SQLException;
    }

    private final DataSource sourceDeDonnees;

    protected DaoJdbc(DataSource sourceDeDonnees) {
        this.sourceDeDonnees = sourceDeDonnees;
    }

    protected <T> List<T> lister(String sql, Convertisseur<T> convertisseur, Object... parametres) {
        return avecConnexion(sql, connexion -> {
            try (PreparedStatement requete = connexion.prepareStatement(sql)) {
                renseigner(requete, parametres);
                try (ResultSet resultat = requete.executeQuery()) {
                    List<T> elements = new ArrayList<>();
                    while (resultat.next()) {
                        elements.add(convertisseur.convertir(resultat));
                    }
                    return elements;
                }
            }
        });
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

    protected int executer(String sql, Object... parametres) {
        return avecConnexion(sql, connexion -> {
            try (PreparedStatement requete = connexion.prepareStatement(sql)) {
                renseigner(requete, parametres);
                return requete.executeUpdate();
            }
        });
    }

    private <T> T avecConnexion(String sql, TravailSql<T> travail) {
        try {
            Connection connexionTransaction = GestionnaireTransactionJdbc.connexionEnCours();
            if (connexionTransaction != null) {
                return travail.executer(connexionTransaction);
            }
            try (Connection connexion = sourceDeDonnees.getConnection()) {
                return travail.executer(connexion);
            }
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