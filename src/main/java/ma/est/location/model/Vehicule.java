package ma.est.location.model;

public class Vehicule {

    private int id;
    private String immatriculation;
    private String marque;
    private String modele;
    private Integer annee;
    private Carburant carburant;
    private Integer kilometrage;
    private BigDecimal prixJour;
    private StatutVehicule statut = StatutVehicule.DISPONIBLE;
    private Integer idCategorie;
    private String libelleCategorie;
}