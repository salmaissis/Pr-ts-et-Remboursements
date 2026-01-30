package util;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initializeDatabase() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS client (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "nom VARCHAR(100) NOT NULL, " +
                "categorie VARCHAR(50) NOT NULL, " +
                "ville VARCHAR(50) NOT NULL" +
                ")"
            );
            System.out.println("Client table created or already exists");
            
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS pret (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "client_id INT NOT NULL, " +
                "montant DECIMAL(10,2) NOT NULL, " +
                "taux INT NOT NULL, " +
                "date_debut DATE NOT NULL, " +
                "FOREIGN KEY (client_id) REFERENCES client(id) ON DELETE CASCADE" +
                ")"
            );
            System.out.println("Pret table created or already exists");

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS remboursement (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "pret_id INT NOT NULL, " +
                "date_remboursement DATE NOT NULL, " +
                "montant DECIMAL(10,2) NOT NULL, " +
                "FOREIGN KEY (pret_id) REFERENCES pret(id) ON DELETE CASCADE" +
                ")"
            );
            System.out.println("Remboursement table created or already exists");
            System.out.println("Database initialization completed successfully!");

        } catch (Exception e) {
            System.err.println("Database initialization error:");
            e.printStackTrace();
        }
    }
}
