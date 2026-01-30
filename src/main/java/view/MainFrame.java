package view;

import javax.swing.*;
import util.AppDataManager;

/**
 *
 * @author isalm
 */
public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Gestion des Prêts et Remboursements");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        AppDataManager dataManager = AppDataManager.getInstance();
        
        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Clients", new ClientPanel(dataManager));
        tabs.add("Prêts", new PretPanel(dataManager));
        tabs.add("Remboursements", new RemboursementPanel(dataManager));
        tabs.add("Statistiques", new StatPanel(dataManager));

        add(tabs);
    }
}
