package view;

/**
 *
 * @author isalm
 */
import service.ClientService;
import service.PretService;
import util.AppDataManager;
import util.DataChangeListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import model.Client;
import model.Pret;

public class PretPanel extends JPanel implements DataChangeListener {

    private PretService pretService;
    private ClientService clientService;
    private AppDataManager appDataManager;

    private JTable table;
    private DefaultTableModel model;
    private JComboBox<Client> cbClients;
    private JTextField txtMontant, txtTaux;
    private boolean isFilteringNonRemboursed = false;

    public PretPanel() {
        this(null);
    }

    public PretPanel(AppDataManager appDataManager) {
        this.appDataManager = appDataManager;
        if (appDataManager != null) {
            this.pretService = appDataManager.getPretService();
            this.clientService = appDataManager.getClientService();
            appDataManager.registerListener(this);
        } else {
            this.pretService = new PretService();
            this.clientService = new ClientService();
        }

        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        List<Client> clients = new java.util.ArrayList<>();
        try {
            clients = clientService.getAllClients();
        } catch (Exception e) {
            System.err.println("Database not ready yet");
        }
        cbClients = new JComboBox<>(clients.toArray(new Client[0]));
        txtMontant = new JTextField(10);
        txtTaux = new JTextField(10);
        JButton btnAdd = new JButton("Accorder prêt");
        JButton btnNonRemb = new JButton("Prêts non remboursés");
        JButton btnDelete = new JButton("Supprimer");

        int componentHeight = 28;
        cbClients.setPreferredSize(new Dimension(cbClients.getPreferredSize().width, componentHeight));
        txtMontant.setPreferredSize(new Dimension(100, componentHeight));
        txtTaux.setPreferredSize(new Dimension(100, componentHeight));
        btnAdd.setPreferredSize(new Dimension(150, componentHeight));
        btnNonRemb.setPreferredSize(new Dimension(180, componentHeight));
        btnDelete.setPreferredSize(new Dimension(120, componentHeight));

        JPanel form = new JPanel(new BorderLayout(5, 5));
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Accorder Prêt"),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JPanel firstRow = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        firstRow.add(new JLabel("Client"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.4;
        firstRow.add(cbClients, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0;
        firstRow.add(new JLabel("Montant"), gbc);

        gbc.gridx = 3;
        gbc.weightx = 0.4;
        firstRow.add(txtMontant, gbc);

        JPanel secondRow = new JPanel(new GridBagLayout());
        GridBagConstraints gbc2 = new GridBagConstraints();
        gbc2.insets = new Insets(5, 5, 5, 5);
        gbc2.fill = GridBagConstraints.HORIZONTAL;
        gbc2.anchor = GridBagConstraints.CENTER;

        gbc2.gridx = 0;
        gbc2.gridy = 0;
        gbc2.weightx = 0;
        secondRow.add(new JLabel("Taux (%)"), gbc2);

        gbc2.gridx = 1;
        gbc2.weightx = 0.15;
        secondRow.add(txtTaux, gbc2);

        gbc2.gridx = 2;
        gbc2.weightx = 0.15;
        secondRow.add(btnAdd, gbc2);

        gbc2.gridx = 3;
        gbc2.weightx = 0.15;
        secondRow.add(btnNonRemb, gbc2);

        gbc2.gridx = 4;
        gbc2.weightx = 0.15;
        secondRow.add(btnDelete, gbc2);

        form.add(firstRow, BorderLayout.NORTH);
        form.add(secondRow, BorderLayout.CENTER);

        add(form, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"ID", "Client", "Montant", "Taux", "Date"}, 0);
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        try {
            loadPrets(pretService.getAllPrets());
        } catch (Exception e) {
            System.err.println("Database not ready yet");
        }

        btnAdd.addActionListener(e -> {
            if (txtMontant.getText().isEmpty() || txtTaux.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs");
                return;
            }
            try {
                Client selectedClient = (Client) cbClients.getSelectedItem();
                Pret p = pretService.createPret(
                        selectedClient,
                        Double.parseDouble(txtMontant.getText()),
                        Integer.parseInt(txtTaux.getText()),
                        new Date()
                );
                txtMontant.setText("");
                txtTaux.setText("");
                JOptionPane.showMessageDialog(this, "Prêt accordé avec succès");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Montant et taux doivent être des nombres");
            }
        });

        btnNonRemb.addActionListener(e -> {
            isFilteringNonRemboursed = !isFilteringNonRemboursed;
            if (isFilteringNonRemboursed) {
                loadPrets(pretService.getPretNonRembourses());
            } else {
                loadPrets(pretService.getAllPrets());
            }
        });

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Sélectionnez un prêt à supprimer");
                return;
            }
            int pretId = (int) model.getValueAt(row, 0);
            pretService.deletePret(pretId);
            JOptionPane.showMessageDialog(this, "Prêt supprimé avec succès");
        });
    }

    private void loadPrets(List<Pret> prets) {
        model.setRowCount(0);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        for (Pret p : prets) {
            model.addRow(new Object[]{
                p.getId(),
                p.getClient().getNom(),
                p.getMontant(),
                p.getTaux() + "%",
                dateFormat.format(p.getDateDebut())
            });
        }
    }

    private void refreshClientDropdown() {
        Client selectedClient = (Client) cbClients.getSelectedItem();
        List<Client> clients = clientService.getAllClients();
        cbClients.removeAllItems();
        for (Client c : clients) {
            cbClients.addItem(c);
        }
        if (selectedClient != null && clients.contains(selectedClient)) {
            cbClients.setSelectedItem(selectedClient);
        }
    }

    @Override
    public void onClientsChanged() {
        refreshClientDropdown();
    }

    @Override
    public void onPretsChanged() {
        isFilteringNonRemboursed = false;
        loadPrets(pretService.getAllPrets());
    }

    @Override
    public void onRemboursmentsChanged() {
        if (isFilteringNonRemboursed) {
            loadPrets(pretService.getPretNonRembourses());
        } else {
            loadPrets(pretService.getAllPrets());
        }
    }
}
