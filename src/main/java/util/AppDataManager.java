package util;

import service.ClientService;
import service.PretService;
import service.RemboursementService;
import java.util.ArrayList;
import java.util.List;

public class AppDataManager {
    
    private static AppDataManager instance;
    
    private List<DataChangeListener> listeners;
    private ClientService clientService;
    private PretService pretService;
    private RemboursementService remboursementService;
    
    private AppDataManager() {
        this.listeners = new ArrayList<>();
        this.clientService = new ClientService(this);
        this.pretService = new PretService(this);
        this.remboursementService = new RemboursementService(this);
    }
    
   
    public static AppDataManager getInstance() {
        if (instance == null) {
            instance = new AppDataManager();
        }
        return instance;
    }
  
    public void registerListener(DataChangeListener listener) {
        if (!listeners.contains(listener)) {
            listeners.add(listener);
        }
    }
    
    public void unregisterListener(DataChangeListener listener) {
        listeners.remove(listener);
    }
    
    public void notifyClientsChanged() {
        for (DataChangeListener listener : listeners) {
            listener.onClientsChanged();
        }
    }
    
    public void notifyPretsChanged() {
        for (DataChangeListener listener : listeners) {
            listener.onPretsChanged();
        }
    }
    
    public void notifyRemboursmentsChanged() {
        for (DataChangeListener listener : listeners) {
            listener.onRemboursmentsChanged();
        }
    }
    
    public ClientService getClientService() {
        return clientService;
    }
    
    public PretService getPretService() {
        return pretService;
    }
    
    public RemboursementService getRemboursementService() {
        return remboursementService;
    }
}
