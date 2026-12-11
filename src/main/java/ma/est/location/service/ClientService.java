package ma.est.location.service;

public interface ClientService {

    List<Client> lister();

    Optional<Client> trouver(int id);

    void enregistrer(Client client);

    void supprimer(int id);
}