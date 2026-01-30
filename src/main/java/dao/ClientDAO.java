package dao;

import java.util.List;
import model.Client;

public interface ClientDAO {
    void create(Client client);
    void update(Client client);
    void delete(int id);
    Client findById(int id);
    List<Client> findAll();
    List<Client> findByCategorie(String categorie);
}
