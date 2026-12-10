package ma.est.location.service;

public class AuthentificationServiceImpl implements AuthentificationService {

    private final UtilisateurDao utilisateurDao;

    public AuthentificationServiceImpl(UtilisateurDao utilisateurDao) {
        this.utilisateurDao = utilisateurDao;
    }

    @Override
    public Optional<Utilisateur> authentifier(String nomUtilisateur, String motDePasse) {
        if (nomUtilisateur == null || motDePasse == null) {
            return Optional.empty();
        }
        return utilisateurDao.trouverParNomUtilisateur(nomUtilisateur)
                .filter(utilisateur -> MotDePasseUtil.verifier(motDePasse, utilisateur.getMotDePasse()))
                .map(Utilisateur::sansMotDePasse);
    }
}