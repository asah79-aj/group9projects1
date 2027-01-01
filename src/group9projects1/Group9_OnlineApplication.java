package group9projects1;

import view.LoginFram;
import javax.swing.SwingUtilities;

public class Group9_OnlineApplication {

    public static void main(String[] args) {

        // Buttons with no colour of their own are white, as in the Design tab
        javax.swing.UIManager.put("Button.background", java.awt.Color.WHITE);

        SwingUtilities.invokeLater(() -> {
            LoginFram login = new LoginFram();
            login.setVisible(true);
        });

    }
}