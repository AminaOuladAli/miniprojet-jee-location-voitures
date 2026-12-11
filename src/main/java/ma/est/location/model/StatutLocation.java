package ma.est.location.model;

public enum StatutLocation {
    EN_COURS("En cours", "primary"),
    TERMINEE("Terminée", "secondary"),
    ANNULEE("Annulée", "danger");

    private final String libelle;
    private final String couleur;

    StatutLocation(String libelle, String couleur) {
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