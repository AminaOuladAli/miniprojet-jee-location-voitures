package ma.est.location.dao;

public class VehiculeDaoJdbc extends DaoJdbc implements VehiculeDao {

    private static final String SQL_SELECT =
            "SELECT v.id_vehicule, v.immatriculation, v.marque, v.modele, v.annee, v.carburant, "
            + "v.kilometrage, v.prix_jour, v.statut, v.id_categorie, c.libelle AS libelle_categorie, "
            + "EXISTS (SELECT 1 FROM location l WHERE l.id_vehicule = v.id_vehicule "
            + "AND l.statut = 'EN_COURS' AND CURRENT_DATE BETWEEN l.date_debut AND l.date_fin) AS loue "
            + "FROM vehicule v JOIN categorie c ON c.id_categorie = v.id_categorie";
    private static final String SQL_TROUVER_PAR_ID = SQL_SELECT + " WHERE v.id_vehicule = ?";
    private static final String SQL_EXISTE_IMMATRICULATION =
            "SELECT COUNT(*) FROM vehicule WHERE immatriculation = ? AND id_vehicule <> ?";
    private static final String SQL_COMPTER_LOCATIONS =
            "SELECT COUNT(*) FROM location WHERE id_vehicule = ?";
    private static final String SQL_INSERER =
            "INSERT INTO vehicule (immatriculation, marque, modele, annee, carburant, kilometrage, "
            + "prix_jour, statut, id_categorie) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String SQL_MODIFIER =
            "UPDATE vehicule SET immatriculation = ?, marque = ?, modele = ?, annee = ?, carburant = ?, "
            + "kilometrage = ?, prix_jour = ?, statut = ?, id_categorie = ? WHERE id_vehicule = ?";
    private static final String SQL_SUPPRIMER = "DELETE FROM vehicule WHERE id_vehicule = ?";
    private static final String SQL_VERROUILLER = SQL_TROUVER_PAR_ID + " FOR UPDATE OF v";
    private static final String SQL_MODIFIER_KILOMETRAGE =
            "UPDATE vehicule SET kilometrage = ? WHERE id_vehicule = ?";
    private static final String SQL_COMPTER_LOCATIONS_EN_COURS =
            "SELECT COUNT(*) FROM location WHERE id_vehicule = ? AND statut = ?";

    public VehiculeDaoJdbc(DataSource sourceDeDonnees) {
        super(sourceDeDonnees);
    }

    @Override
    public List<Vehicule> rechercher(CritereVehicule critere) {
        StringBuilder sql = new StringBuilder(SQL_SELECT).append(" WHERE 1 = 1");
        List<Object> parametres = new ArrayList<>();
        if (critere.getTexte() != null) {
            sql.append(" AND (v.marque LIKE ? OR v.modele LIKE ? OR v.immatriculation LIKE ?)");
            String motif = "%" + critere.getTexte() + "%";
            parametres.addAll(List.of(motif, motif, motif));
        }
        if (critere.getIdCategorie() != null) {
            sql.append(" AND v.id_categorie = ?");
            parametres.add(critere.getIdCategorie());
        }
        if (critere.getStatut() != null) {
            sql.append(" AND v.statut = ?");
            parametres.add(critere.getStatut().name());
        }
        if (critere.getCarburant() != null) {
            sql.append(" AND v.carburant = ?");
            parametres.add(critere.getCarburant().name());
        }
        sql.append(" ORDER BY v.marque, v.modele");
        return lister(sql.toString(), VehiculeDaoJdbc::convertir, parametres.toArray());
    }

    @Override
    public Optional<Vehicule> trouverParId(int id) {
        return trouver(SQL_TROUVER_PAR_ID, VehiculeDaoJdbc::convertir, id);
    }

    @Override
    public boolean existeImmatriculation(String immatriculation, int idExclu) {
        return existe(SQL_EXISTE_IMMATRICULATION, immatriculation, idExclu);
    }

    @Override
    public int compterLocations(int id) {
        return compter(SQL_COMPTER_LOCATIONS, id);
    }

    @Override
    public void inserer(Vehicule v) {
        executer(SQL_INSERER, v.getImmatriculation(), v.getMarque(), v.getModele(), v.getAnnee(),
                v.getCarburant().name(), v.getKilometrage(), v.getPrixJour(), v.getStatut().name(),
                v.getIdCategorie());
    }

    @Override
    public void modifier(Vehicule v) {
        executer(SQL_MODIFIER, v.getImmatriculation(), v.getMarque(), v.getModele(), v.getAnnee(),
                v.getCarburant().name(), v.getKilometrage(), v.getPrixJour(), v.getStatut().name(),
                v.getIdCategorie(), v.getId());
    }
    @Override
    public Optional<Vehicule> verrouillerParId(int id) {
        return trouver(SQL_VERROUILLER, VehiculeDaoJdbc::convertir, id);
    }

    @Override
    public void modifierKilometrage(int id, int kilometrage) {
        executer(SQL_MODIFIER_KILOMETRAGE, kilometrage, id);
    }

    @Override
    public int compterLocationsEnCours(int id) {
        return compter(SQL_COMPTER_LOCATIONS_EN_COURS, id, StatutLocation.EN_COURS.name());
    }

    @Override
    public void supprimer(int id) {
        executer(SQL_SUPPRIMER, id);
    }

    private static Vehicule convertir(ResultSet resultat) throws SQLException {
        Vehicule vehicule = new Vehicule();
        vehicule.setId(resultat.getInt("id_vehicule"));
        vehicule.setImmatriculation(resultat.getString("immatriculation"));
        vehicule.setMarque(resultat.getString("marque"));
        vehicule.setModele(resultat.getString("modele"));
        vehicule.setAnnee(resultat.getInt("annee"));
        vehicule.setCarburant(Carburant.valueOf(resultat.getString("carburant")));
        vehicule.setKilometrage(resultat.getInt("kilometrage"));
        vehicule.setPrixJour(resultat.getBigDecimal("prix_jour"));
        vehicule.setStatut(StatutVehicule.valueOf(resultat.getString("statut")));
        vehicule.setIdCategorie(resultat.getInt("id_categorie"));
        vehicule.setLibelleCategorie(resultat.getString("libelle_categorie"));
        vehicule.setLoue(resultat.getBoolean("loue"));
        return vehicule;
    }
}