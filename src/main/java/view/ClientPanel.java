package view;

/**
 *
 * @author isalm
 */

import service.ClientService;
import util.AppDataManager;
import util.DataChangeListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import model.Client;

public class ClientPanel extends JPanel implements DataChangeListener {

    private ClientService clientService;
    private AppDataManager appDataManager;
    private JTable table;
    private DefaultTableModel model;
    private JTextField txtNom, txtVille;
    private JComboBox<String> cbCategorie;
    private int selectedClientId = -1;

    public ClientPanel() {
        this(null);
    }
    
    public ClientPanel(AppDataManager appDataManager) {
        this.appDataManager = appDataManager;
        if (appDataManager != null) {
            this.clientService = appDataManager.getClientService();
            appDataManager.registerListener(this);
        } else {
            this.clientService = new ClientService();
        }
        
        initComponents();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(3, 4, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Ajouter/Modifier Client"));
        txtNom = new JTextField();
        txtVille = new JTextField();
        cbCategorie = new JComboBox<>(new String[]{"Particulier", "Entreprise", "VIP"});

        JButton btnAdd = new JButton("Ajouter");
        JButton btnUpdate = new JButton("Modifier");
        JButton btnDelete = new JButton("Supprimer");

        form.add(new JLabel("Nom"));
        form.add(txtNom);
        form.add(new JLabel("Ville"));
        form.add(txtVille);
        form.add(new JLabel("Catégorie"));
        form.add(cbCategorie);
        form.add(new JLabel());
        form.add(new JLabel());
        form.add(btnAdd);
        form.add(btnUpdate);
        form.add(btnDelete);
        form.add(new JLabel());

        add(form, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID", "Nom", "Catégorie", "Ville"}, 0);
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        try {
            loadClients(clientService.getAllClients());
        } catch (Exception e) {
            System.err.println("Database not ready yet");
        }

        JPanel south = new JPanel();
        JComboBox<String> filterCat = new JComboBox<>(new String[]{"Tous", "Particulier", "Entreprise", "VIP"});
        south.add(new JLabel("Filtrer par catégorie"));
        south.add(filterCat);
        add(south, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> {
            if (txtNom.getText().isEmpty() || txtVille.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs");
                return;
            }
            clientService.createClient(
                txtNom.getText(),
                cbCategorie.getSelectedItem().toString(),
                txtVille.getText()
            );
            txtNom.setText("");
            txtVille.setText("");
            JOptionPane.showMessageDialog(this, "Client ajouté avec succès");
        });

        btnUpdate.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Sélectionnez un client à modifier");
                return;
            }
            int clientId = (int) model.getValueAt(row, 0);
            Client client = clientService.getClient(clientId);
            if (client != null) {
                client.setNom(txtNom.getText());
                client.setVille(txtVille.getText());
                client.setCategorie(cbCategorie.getSelectedItem().toString());
                clientService.updateClient(client);
                txtNom.setText("");
                txtVille.setText("");
                JOptionPane.showMessageDialog(this, "Client modifié avec succès");
            }
        });

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Sélectionnez un client à supprimer");
                return;
            }
            int clientId = (int) model.getValueAt(row, 0);
            clientService.deleteClient(clientId);
            JOptionPane.showMessageDialog(this, "Client supprimé avec succès");
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                txtNom.setText(model.getValueAt(row, 1).toString());
                txtVille.setText(model.getValueAt(row, 3).toString());
                cbCategorie.setSelectedItem(model.getValueAt(row, 2).toString());
            }
        });

        filterCat.addActionListener(e -> {
            String cat = filterCat.getSelectedItem().toString();
            if (cat.equals("Tous")) {
                loadClients(clientService.getAllClients());
            } else {
                loadClients(clientService.getClientsByCategory(cat));
            }
        });
    }

    private void loadClients(List<Client> clients) {
        model.setRowCount(0);
        for (Client c : clients) {
            model.addRow(new Object[]{
                    c.getId(),
                    c.getNom(),
                    c.getCategorie(),
                    c.getVille()
            });
        }
    }
    
    @Override
    public void onClientsChanged() {
        loadClients(clientService.getAllClients());
    }
    
    @Override
    public void onPretsChanged() {
    }
    
    @Override
    public void onRemboursmentsChanged() {
    }
}
