package service;

import dao.RemboursementDAO;
import dao.impl.RemboursementDAOImpl;
import java.util.Date;
import java.util.List;
import model.Pret;
import model.Remboursement;
import util.AppDataManager;

/**
 * @author isalm
 */
public class RemboursementService {
    
    private RemboursementDAO remboursementDAO;
    private AppDataManager appDataManager;
    
    public RemboursementService() {
        this.remboursementDAO = new RemboursementDAOImpl();
        this.appDataManager = null;
    }
    
    public RemboursementService(AppDataManager appDataManager) {
        this.remboursementDAO = new RemboursementDAOImpl();
        this.appDataManager = appDataManager;
    }
    
    public Remboursement createRemboursement(Pret pret, Date date, double montant) {
        Remboursement remboursement = new Remboursement(pret, date, montant, 0);
        remboursementDAO.create(remboursement);
        if (appDataManager != null) {
            appDataManager.notifyRemboursmentsChanged();
            appDataManager.notifyPretsChanged();
        }
        return remboursement;
    }
    
    public Remboursement getRemboursement(int id) {
        return remboursementDAO.findById(id);
    }
    
    public List<Remboursement> getAllRemboursements() {
        return remboursementDAO.findAll();
    }
    
    public void updateRemboursement(Remboursement remboursement) {
        remboursementDAO.update(remboursement);
        if (appDataManager != null) {
            appDataManager.notifyRemboursmentsChanged();
            appDataManager.notifyPretsChanged();
        }
    }
    
    public void deleteRemboursement(int id) {
        remboursementDAO.delete(id);
        if (appDataManager != null) {
            appDataManager.notifyRemboursmentsChanged();
            appDataManager.notifyPretsChanged();
        }
    }
    
    public List<Remboursement> getRemboursementsByPret(int pretId) {
        return remboursementDAO.findByPret(pretId);
    }
}
