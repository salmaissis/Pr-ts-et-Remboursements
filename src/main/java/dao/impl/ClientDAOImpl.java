
package dao.impl;

import dao.ClientDAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Client;
import util.DBConnection;

/**
 *
 * @author isalm
 */

public class ClientDAOImpl implements ClientDAO {

    @Override
    public void create(Client c) {
        String sql = "INSERT INTO client(nom, categorie, ville) VALUES (?, ?, ?)";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, c.getNom());
            ps.setString(2, c.getCategorie());
            ps.setString(3, c.getVille());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Client findById(int id) {
        String sql = "SELECT * FROM client WHERE id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Client c = new Client(
                    rs.getString("nom"),
                    rs.getString("categorie"),
                    rs.getString("ville")
                );
                c.setId(rs.getInt("id"));
                return c;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Client> findAll() {
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT * FROM client";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Client c = new Client(
                    rs.getString("nom"),
                    rs.getString("categorie"),
                    rs.getString("ville")
                );
                c.setId(rs.getInt("id"));
                clients.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return clients;
    }

    @Override
    public void update(Client c) {
        String sql = "UPDATE client SET nom = ?, categorie = ?, ville = ? WHERE id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, c.getNom());
            ps.setString(2, c.getCategorie());
            ps.setString(3, c.getVille());
            ps.setInt(4, c.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM client WHERE id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Client> findByCategorie(String categorie) {
        List<Client> clients = new ArrayList<>();
        String sql = "SELECT * FROM client WHERE categorie=?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, categorie);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Client c = new Client(
                    rs.getString("nom"),
                    rs.getString("categorie"),
                    rs.getString("ville")
                );
                c.setId(rs.getInt("id"));
                clients.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return clients;
    }
}
