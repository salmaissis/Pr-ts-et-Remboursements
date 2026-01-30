package view;

/**
 *
 * @author isalm
 */
import service.PretService;
import service.RemboursementService;
import util.AppDataManager;
import util.DataChangeListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import model.Pret;
import model.Remboursement;

public class RemboursementPanel extends JPanel implements DataChangeListener {

    private RemboursementService remboursementService;
    private PretService pretService;
    private AppDataManager appDataManager;

    private JTable table;
    private DefaultTableModel model;
    private JComboBox<Pret> cbPret;
    private JTextField txtMontant;

    public RemboursementPanel() {
        this(null);
    }
    
    public RemboursementPanel(AppDataManager appDataManager) {
        this.appDataManager = appDataManager;
        if (appDataManager != null) {
            this.remboursementService = appDataManager.getRemboursementService();
            this.pretService = appDataManager.getPretService();
            appDataManager.registerListener(this);
        } else {
            this.remboursementService = new RemboursementService();
            this.pretService = new PretService();
        }
        
        initComponents();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());

        JPanel form = new JPanel();
        form.setBorder(BorderFactory.createTitledBorder("Rembourser Prêt"));
        
        GridBagLayout gbl = new GridBagLayout();
        form.setLayout(gbl);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        List<Pret> prets = new java.util.ArrayList<>();
        try {
            prets = pretService.getAllPrets();
        } catch (Exception e) {
            System.err.println("Database not ready yet");
        }
        cbPret = new JComboBox<>(prets.toArray(new Pret[0]));
        cbPret.setRenderer(new PretComboBoxRenderer());
        txtMontant = new JTextField();
        JButton btnAdd = new JButton("Rembourser");
        JButton btnEncours = new JButton("Encours client");
        JButton btnDelete = new JButton("Supprimer");
        Dimension comboSize = cbPret.getPreferredSize();
        txtMontant.setPreferredSize(new Dimension(comboSize.width, comboSize.height));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        form.add(new JLabel("Prêt"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        form.add(cbPret, gbc);
        
        gbc.gridx = 2;
        gbc.weightx = 0;
        form.add(new JLabel("Montant"), gbc);
        
        gbc.gridx = 3;
        gbc.weightx = 1.0;
        form.add(txtMontant, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.5;
        form.add(btnAdd, gbc);
        
        gbc.gridx = 1;
        form.add(btnEncours, gbc);
        
        gbc.gridx = 2;
        form.add(btnDelete, gbc);
        
        gbc.gridx = 3;
        form.add(new JLabel(), gbc);

        add(form, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"ID", "Prêt", "Date", "Montant"}, 0);
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        try {
            loadRemboursements();
        } catch (Exception e) {
            System.err.println("Database not ready yet");
        }

        btnAdd.addActionListener(e -> {
            if (txtMontant.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Veuillez entrer le montant");
                return;
            }
            try {
                Pret selectedPret = (Pret) cbPret.getSelectedItem();
                Remboursement r = remboursementService.createRemboursement(
                    selectedPret,
                    new Date(),
                    Double.parseDouble(txtMontant.getText())
                );
                txtMontant.setText("");
                JOptionPane.showMessageDialog(this, "Remboursement enregistré avec succès");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Le montant doit être un nombre");
            }
        });

        btnEncours.addActionListener(e -> {
            Pret p = (Pret) cbPret.getSelectedItem();
            if (p != null) {
                double encours = pretService.getEncoursClient(p.getClient().getId());
                JOptionPane.showMessageDialog(this,
                        "Encours du client : " + encours + " DH");
            }
        });

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Sélectionnez un remboursement à supprimer");
                return;
            }
            int remboursementId = (int) model.getValueAt(row, 0);
            remboursementService.deleteRemboursement(remboursementId);
            JOptionPane.showMessageDialog(this, "Remboursement supprimé avec succès");
        });
    }

    private void loadRemboursements() {
        model.setRowCount(0);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        for (Remboursement r : remboursementService.getAllRemboursements()) {
            String pretDescription = formatPretDescription(r.getPret());
            model.addRow(new Object[]{
                r.getId(),
                pretDescription,
                dateFormat.format(r.getDate()),
                r.getMontant()
            });
        }
    }
    
    private String formatPretDescription(Pret pret) {
        return "Pret: " + pret.getClient().getNom() + 
               ", montant: " + pret.getMontant() + 
               ", taux: " + pret.getTaux() + "%";
    }
    
    private void refreshPretDropdown() {
        Pret selectedPret = (Pret) cbPret.getSelectedItem();
        List<Pret> prets = pretService.getAllPrets();
        cbPret.removeAllItems();
        for (Pret p : prets) {
            cbPret.addItem(p);
        }
        if (selectedPret != null && prets.contains(selectedPret)) {
            cbPret.setSelectedItem(selectedPret);
        }
    }
    
    @Override
    public void onClientsChanged() {
        refreshPretDropdown();
    }
    
    @Override
    public void onPretsChanged() {
        refreshPretDropdown();
        loadRemboursements();
    }
    
    @Override
    public void onRemboursmentsChanged() {
        loadRemboursements();
    }
    
    private class PretComboBoxRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, 
                                                       boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof Pret) {
                Pret pret = (Pret) value;
                setText(formatPretDescription(pret));
            }
            return this;
        }
    }
}
