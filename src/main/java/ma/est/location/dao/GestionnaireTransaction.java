package ma.est.location.dao;

public interface GestionnaireTransaction {

    /**
     * Exécute le travail dans une transaction : commit si tout réussit,
     * rollback si une exception est lancée (puis elle est relancée).
     */
    void executer(Runnable travail);
}