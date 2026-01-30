package dao.impl;

import dao.PretDAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Client;
import model.Pret;
import util.DBConnection;

/**
 * 
 * @author isalm
 */
public class PretDAOImpl implements PretDAO {

    @Override
    public void create(Pret pret) {
        String sql = "INSERT INTO pret(client_id, montant, taux, date_debut) VALUES (?, ?, ?, ?)";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, pret.getClient().getId());
            ps.setDouble(2, pret.getMontant());
            ps.setInt(3, pret.getTaux());
            ps.setDate(4, new java.sql.Date(pret.getDateDebut().getTime()));
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Pret findById(int id) {
        String sql = "SELECT * FROM pret WHERE id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Pret p = new Pret();
                p.setId(rs.getInt("id"));
                // Load client
                Client client = new ClientDAOImpl().findById(rs.getInt("client_id"));
                p.setClient(client);
                p.setMontant(rs.getDouble("montant"));
                p.setTaux(rs.getInt("taux"));
                p.setDateDebut(new java.util.Date(rs.getDate("date_debut").getTime()));
                return p;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Pret> findAll() {
        List<Pret> prets = new ArrayList<>();
        String sql = "SELECT * FROM pret";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Pret p = new Pret();
                p.setId(rs.getInt("id"));
                Client client = new ClientDAOImpl().findById(rs.getInt("client_id"));
                p.setClient(client);
                p.setMontant(rs.getDouble("montant"));
                p.setTaux(rs.getInt("taux"));
                p.setDateDebut(new java.util.Date(rs.getDate("date_debut").getTime()));
                prets.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return prets;
    }

    @Override
    public void update(Pret pret) {
        String sql = "UPDATE pret SET client_id = ?, montant = ?, taux = ?, date_debut = ? WHERE id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, pret.getClient().getId());
            ps.setDouble(2, pret.getMontant());
            ps.setInt(3, pret.getTaux());
            ps.setDate(4, new java.sql.Date(pret.getDateDebut().getTime()));
            ps.setInt(5, pret.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM pret WHERE id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Pret> findNonRembourses() {
        List<Pret> prets = new ArrayList<>();
        String sql = "SELECT DISTINCT p.* FROM pret p LEFT JOIN remboursement r ON p.id = r.pret_id WHERE r.id IS NULL OR p.id NOT IN (SELECT DISTINCT pret_id FROM remboursement)";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Pret p = new Pret();
                p.setId(rs.getInt("id"));
                Client client = new ClientDAOImpl().findById(rs.getInt("client_id"));
                p.setClient(client);
                p.setMontant(rs.getDouble("montant"));
                p.setTaux(rs.getInt("taux"));
                p.setDateDebut(new java.util.Date(rs.getDate("date_debut").getTime()));
                prets.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return prets;
    }

    @Override
    public double getEncoursClient(int clientId) {
        double encours = 0;
        String sql = "SELECT SUM(montant) as total FROM pret WHERE client_id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, clientId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                encours = rs.getDouble("total");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return encours;
    }

    private void setId(int id) {
    }
}
