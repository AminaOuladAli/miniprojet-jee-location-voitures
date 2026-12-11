package ma.est.location.dao;

public class GestionnaireTransactionJdbc implements GestionnaireTransaction {

    private static final ThreadLocal<Connection> CONNEXION_EN_COURS = new ThreadLocal<>();

    private final DataSource sourceDeDonnees;

    public GestionnaireTransactionJdbc(DataSource sourceDeDonnees) {
        this.sourceDeDonnees = sourceDeDonnees;
    }

    static Connection connexionEnCours() {
        return CONNEXION_EN_COURS.get();
    }

    @Override
    public void executer(Runnable travail) {
        if (CONNEXION_EN_COURS.get() != null) {
            travail.run();
            return;
        }
        try (Connection connexion = sourceDeDonnees.getConnection()) {
            connexion.setAutoCommit(false);
            connexion.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
            CONNEXION_EN_COURS.set(connexion);
            try {
                travail.run();
                connexion.commit();
            } catch (RuntimeException e) {
                connexion.rollback();
                throw e;
            } finally {
                CONNEXION_EN_COURS.remove();
            }
        } catch (SQLException e) {
            throw new AccesDonneesException("Échec de la transaction", e);
        }
    }
}