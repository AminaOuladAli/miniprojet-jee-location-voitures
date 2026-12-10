package ma.est.location.model;

public class Utilisateur {

    private final int id;
    private final String nomUtilisateur;
    private final String motDePasse;
    private final Role role;

    public Utilisateur(int id, String nomUtilisateur, String motDePasse, Role role) {
        this.id = id;
        this.nomUtilisateur = nomUtilisateur;
        this.motDePasse = motDePasse;
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public Role getRole() {
        return role;
    }

    public boolean isAdmin() {
        return role == Role.ADMIN;
    }

    public Utilisateur sansMotDePasse() {
        return new Utilisateur(id, nomUtilisateur, null, role);
    }
}