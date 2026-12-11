package ma.est.location.model;

public enum StatutVehicule {
    DISPONIBLE("Disponible", "success"),
    MAINTENANCE("Maintenance", "warning");

    private final String libelle;
    private final String couleur;

    StatutVehicule(String libelle, String couleur) {
        this.libelle = libelle;
        this.couleur = couleur;
    }

    public String getLibelle() {
        return libelle;
    }

    public String getCouleur() {
        return couleur;
    }
}