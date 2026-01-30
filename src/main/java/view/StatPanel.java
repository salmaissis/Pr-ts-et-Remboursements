package view;

/**
 *
 * @author isalm
 */
import service.ClientService;
import service.PretService;
import service.RemboursementService;
import util.AppDataManager;
import util.DataChangeListener;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import model.Client;
import model.Pret;
import model.Remboursement;

public class StatPanel extends JPanel implements DataChangeListener {

    private ClientService clientService;
    private PretService pretService;
    private RemboursementService remboursementService;
    private AppDataManager appDataManager;
    
    private JPanel statsPanel;
    private JLabel lblTotalClients;
    private JLabel lblTotalPrets;
    private JLabel lblTotalRemboursements;
    private JLabel lblMontantTotalPrets;
    private JLabel lblMontantTotalRemboursements;
    private JLabel lblPretsNonRembourses;

    public StatPanel() {
        this(null);
    }
    
    public StatPanel(AppDataManager appDataManager) {
        this.appDataManager = appDataManager;
        if (appDataManager != null) {
            this.clientService = appDataManager.getClientService();
            this.pretService = appDataManager.getPretService();
            this.remboursementService = appDataManager.getRemboursementService();
            appDataManager.registerListener(this);
        } else {
            this.clientService = new ClientService();
            this.pretService = new PretService();
            this.remboursementService = new RemboursementService();
        }
        
        initComponents();
        refreshStats();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Statistiques"));

        statsPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        lblTotalClients = new JLabel("0");
        lblTotalPrets = new JLabel("0");
        lblTotalRemboursements = new JLabel("0");
        lblMontantTotalPrets = new JLabel("0.00 DH");
        lblMontantTotalRemboursements = new JLabel("0.00 DH");
        lblPretsNonRembourses = new JLabel("0");
        
        statsPanel.add(createStatCard("Total Clients", lblTotalClients));
        statsPanel.add(createStatCard("Total Prêts", lblTotalPrets));
        statsPanel.add(createStatCard("Total Remboursements", lblTotalRemboursements));
        statsPanel.add(createStatCard("Montant Total Prêts", lblMontantTotalPrets));
        statsPanel.add(createStatCard("Montant Total Remboursements", lblMontantTotalRemboursements));
        statsPanel.add(createStatCard("Prêts Non Remboursés", lblPretsNonRembourses));

        add(statsPanel, BorderLayout.CENTER);
    }
    
    private void refreshStats() {
        try {
            int totalClients = clientService.getAllClients().size();
            lblTotalClients.setText(String.valueOf(totalClients));
            
            List<Pret> allPrets = pretService.getAllPrets();
            int totalPrets = allPrets.size();
            lblTotalPrets.setText(String.valueOf(totalPrets));
            
            List<Remboursement> allRemboursements = remboursementService.getAllRemboursements();
            int totalRemboursements = allRemboursements.size();
            lblTotalRemboursements.setText(String.valueOf(totalRemboursements));
            
            double totalMontantPrets = allPrets.stream()
                    .mapToDouble(Pret::getMontant).sum();
            lblMontantTotalPrets.setText(String.format("%.2f DH", totalMontantPrets));
            
            double totalMontantRemboursements = allRemboursements.stream()
                    .mapToDouble(Remboursement::getMontant).sum();
            lblMontantTotalRemboursements.setText(String.format("%.2f DH", totalMontantRemboursements));
            
            int pretsNonRembourses = pretService.getPretNonRembourses().size();
            lblPretsNonRembourses.setText(String.valueOf(pretsNonRembourses));
        } catch (Exception e) {
            System.err.println("Database not ready: " + e.getMessage());
        }
    }

    private JPanel createStatCard(String title, JLabel valueLabel) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        card.setBackground(new Color(240, 240, 240));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        valueLabel.setFont(new Font("Arial", Font.BOLD, 24));
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        valueLabel.setForeground(new Color(0, 100, 200));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }
    
    @Override
    public void onClientsChanged() {
        refreshStats();
    }
    
    @Override
    public void onPretsChanged() {
        refreshStats();
    }
    
    @Override
    public void onRemboursmentsChanged() {
        refreshStats();
    }
}
