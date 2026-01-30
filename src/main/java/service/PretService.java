package service;

import dao.PretDAO;
import dao.impl.PretDAOImpl;
import java.util.Date;
import java.util.List;
import model.Client;
import model.Pret;
import util.AppDataManager;

/**
 * @author isalm
 */
public class PretService {
    
    private PretDAO pretDAO;
    private AppDataManager appDataManager;
    
    public PretService() {
        this.pretDAO = new PretDAOImpl();
        this.appDataManager = null;
    }
    
    public PretService(AppDataManager appDataManager) {
        this.pretDAO = new PretDAOImpl();
        this.appDataManager = appDataManager;
    }
    
    public Pret createPret(Client client, double montant, int taux, Date dateDebut) {
        Pret pret = new Pret(client, montant, taux, dateDebut);
        pretDAO.create(pret);
        if (appDataManager != null) {
            appDataManager.notifyPretsChanged();
        }
        return pret;
    }
    
    public Pret getPret(int id) {
        return pretDAO.findById(id);
    }
    
    public List<Pret> getAllPrets() {
        return pretDAO.findAll();
    }
    
    public void updatePret(Pret pret) {
        pretDAO.update(pret);
        if (appDataManager != null) {
            appDataManager.notifyPretsChanged();
        }
    }
    
    public void deletePret(int id) {
        pretDAO.delete(id);
        if (appDataManager != null) {
            appDataManager.notifyPretsChanged();
        }
    }
    
    public List<Pret> getPretNonRembourses() {
        return pretDAO.findNonRembourses();
    }
    
    public double getEncoursClient(int clientId) {
        return pretDAO.getEncoursClient(clientId);
    }
}
