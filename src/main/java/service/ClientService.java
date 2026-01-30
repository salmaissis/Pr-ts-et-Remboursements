package service;

import dao.ClientDAO;
import dao.impl.ClientDAOImpl;
import java.util.List;
import model.Client;
import util.AppDataManager;

/**
 * @author isalm
 */
public class ClientService {
    
    private ClientDAO clientDAO;
    private AppDataManager appDataManager;
    
    public ClientService() {
        this.clientDAO = new ClientDAOImpl();
        this.appDataManager = null;
    }
    
    public ClientService(AppDataManager appDataManager) {
        this.clientDAO = new ClientDAOImpl();
        this.appDataManager = appDataManager;
    }
    
    public Client createClient(String nom, String categorie, String ville) {
        Client client = new Client(nom, categorie, ville);
        clientDAO.create(client);
        if (appDataManager != null) {
            appDataManager.notifyClientsChanged();
        }
        return client;
    }
    
    public Client getClient(int id) {
        return clientDAO.findById(id);
    }
    
    public List<Client> getAllClients() {
        return clientDAO.findAll();
    }

    public void updateClient(Client client) {
        clientDAO.update(client);
        if (appDataManager != null) {
            appDataManager.notifyClientsChanged();
        }
    }
    
    public void deleteClient(int id) {
        clientDAO.delete(id);
        if (appDataManager != null) {
            appDataManager.notifyClientsChanged();
        }
    }

    public List<Client> getClientsByCategory(String categorie) {
        return clientDAO.findByCategorie(categorie);
    }
}
