package placementportal;

import placementportal.database.DatabaseInitializer;
import placementportal.gui.LoginFrame;

import javax.swing.SwingUtilities;

public class PlacementPortalApp {
    public static void main(String[] args) {
        // Initialize database
        DatabaseInitializer.initialize();

        // Launch application
        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }
}
