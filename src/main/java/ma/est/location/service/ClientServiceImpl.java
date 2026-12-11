package ma.est.location.service;

public class ClientServiceImpl implements ClientService {

    private final ClientDao clientDao;

    public ClientServiceImpl(ClientDao clientDao) {
        this.clientDao = clientDao;
    }

    @Override
    public List<Client> lister() {
        return clientDao.trouverTous();
    }

    @Override
    public Optional<Client> trouver(int id) {
        return clientDao.trouverParId(id);
    }

    @Override
    public void enregistrer(Client client) {
        Validateur validateur = new Validateur();
        validateur.texte("nom", "Le nom", client.getNom(), 50);
        validateur.texte("prenom", "Le prénom", client.getPrenom(), 50);
        validateur.texte("cin", "Le CIN", client.getCin(), 20);
        validateur.unicite("cin", "Le CIN", client.getCin(),
                cin -> clientDao.existeCin(cin, client.getId()));
        validateur.texte("numeroPermis", "Le numéro de permis", client.getNumeroPermis(), 30);
        validateur.unicite("numeroPermis", "Le numéro de permis", client.getNumeroPermis(),
                permis -> clientDao.existePermis(permis, client.getId()));
        validateur.texte("telephone", "Le téléphone", client.getTelephone(), 20);
        validateur.telephone("telephone", "Le téléphone", client.getTelephone());
        validateur.texteFacultatif("email", "L'email", client.getEmail(), 100);
        validateur.email("email", "L'email", client.getEmail());
        validateur.texteFacultatif("adresse", "L'adresse", client.getAdresse(), 255);
        validateur.verifier();

        if (client.getId() == 0) {
            clientDao.inserer(client);
        } else {
            clientDao.modifier(client);
        }
    }

    @Override
    public void supprimer(int id) {
        if (clientDao.compterLocationsEnCours(id) > 0) {
            throw new RegleMetierException("Ce client a des locations en cours : suppression impossible.");
        }
        if (clientDao.compterLocations(id) > 0) {
            throw new RegleMetierException(
                    "Ce client a un historique de locations : suppression impossible, l'historique est conservé.");
        }
        clientDao.supprimer(id);
    }
}