package ma.est.location.model;

public class Location {

    private int id;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private BigDecimal prixTotal;
    private StatutLocation statut = StatutLocation.EN_COURS;
    private Integer idVehicule;
    private Integer idClient;
    private int idUtilisateur;

    private String libelleVehicule;
    private String immatriculation;
    private Integer kilometrageVehicule;
    private String nomClient;
    private String nomUtilisateur;

    public boolean isEnCours() {
        return statut == StatutLocation.EN_COURS;
    }

    // + getters et setters générés par Eclipse
}