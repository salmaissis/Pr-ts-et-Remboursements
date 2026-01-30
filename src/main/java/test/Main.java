package test;

import javax.swing.SwingUtilities;
import util.DatabaseInitializer;
import view.MainFrame;

/**
 *
 * @author isalm
 */
public class Main {
    public static void main(String[] args) {
        DatabaseInitializer.initializeDatabase();
        
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}

