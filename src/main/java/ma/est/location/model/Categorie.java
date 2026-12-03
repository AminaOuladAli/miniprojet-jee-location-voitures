package ma.est.location.model;

import java.math.BigDecimal;

public class Categorie {

    private int id;
    private String libelle;
    private BigDecimal prixBaseJour;

    public Categorie() {
    }

    public Categorie(int id, String libelle, BigDecimal prixBaseJour) {
        this.id = id;
        this.libelle = libelle;
        this.prixBaseJour = prixBaseJour;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public BigDecimal getPrixBaseJour() {
        return prixBaseJour;
    }

    public void setPrixBaseJour(BigDecimal prixBaseJour) {
        this.prixBaseJour = prixBaseJour;
    }
}