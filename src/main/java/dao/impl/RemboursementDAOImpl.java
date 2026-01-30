package dao.impl;

import dao.RemboursementDAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Pret;
import model.Remboursement;
import util.DBConnection;

/**
 * 
 * @author isalm
 */
public class RemboursementDAOImpl implements RemboursementDAO {

    @Override
    public void create(Remboursement remboursement) {
        String sql = "INSERT INTO remboursement(pret_id, date_remboursement, montant) VALUES (?, ?, ?)";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, remboursement.getPret().getId());
            ps.setDate(2, new java.sql.Date(remboursement.getDate().getTime()));
            ps.setDouble(3, remboursement.getMontant());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Remboursement findById(int id) {
        String sql = "SELECT * FROM remboursement WHERE id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Remboursement r = new Remboursement();
                r.setId(rs.getInt("id"));
                Pret pret = new PretDAOImpl().findById(rs.getInt("pret_id"));
                r.setPret(pret);
                r.setDate(new java.util.Date(rs.getDate("date_remboursement").getTime()));
                r.setMontant(rs.getDouble("montant"));
                return r;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Remboursement> findAll() {
        List<Remboursement> remboursements = new ArrayList<>();
        String sql = "SELECT * FROM remboursement";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Remboursement r = new Remboursement();
                r.setId(rs.getInt("id"));
                Pret pret = new PretDAOImpl().findById(rs.getInt("pret_id"));
                r.setPret(pret);
                r.setDate(new java.util.Date(rs.getDate("date_remboursement").getTime()));
                r.setMontant(rs.getDouble("montant"));
                remboursements.add(r);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return remboursements;
    }

    @Override
    public void update(Remboursement remboursement) {
        String sql = "UPDATE remboursement SET pret_id = ?, date_remboursement = ?, montant = ? WHERE id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, remboursement.getPret().getId());
            ps.setDate(2, new java.sql.Date(remboursement.getDate().getTime()));
            ps.setDouble(3, remboursement.getMontant());
            ps.setInt(4, remboursement.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM remboursement WHERE id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Remboursement> findByPret(int pretId) {
        List<Remboursement> remboursements = new ArrayList<>();
        String sql = "SELECT * FROM remboursement WHERE pret_id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, pretId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Remboursement r = new Remboursement();
                r.setId(rs.getInt("id"));
                Pret pret = new PretDAOImpl().findById(rs.getInt("pret_id"));
                r.setPret(pret);
                r.setDate(new java.util.Date(rs.getDate("date_remboursement").getTime()));
                r.setMontant(rs.getDouble("montant"));
                remboursements.add(r);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return remboursements;
    }

    private void setId(int id) {
    }
}
