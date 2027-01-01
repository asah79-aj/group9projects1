
package controller;

import view.SettingsAdmin;
import view.ADMINPROFILE;
import view.PaymentsADMIN;

import javax.swing.JOptionPane;

public class AdminSettingsController {

    private final SettingsAdmin view;

    public AdminSettingsController(SettingsAdmin view) {
        this.view = view;

        // Account Settings
        view.getAccountSettingsButton().addActionListener(e -> {
            ADMINPROFILE profile = new ADMINPROFILE();
            profile.setDefaultCloseOperation(
                    javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
            profile.setLocationRelativeTo(view);
            profile.setVisible(true);
            view.dispose();
        });

        // Address
        view.getAddressButton().addActionListener(e -> {
            ADMINPROFILE profile = new ADMINPROFILE();
            profile.setDefaultCloseOperation(
                    javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
            profile.setLocationRelativeTo(view);
            profile.setVisible(true);
            view.dispose();
        });

        // Notifications
        view.getNotificationsButton().addActionListener(e -> {
            JOptionPane.showMessageDialog(
                    view,
                    "No new notifications yet.",
                    "Admin Notifications",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        // Payment Methods
        view.getPaymentMethodsButton().addActionListener(e -> {
            PaymentsADMIN payments = new PaymentsADMIN();
            payments.setDefaultCloseOperation(
                    javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
            payments.setLocationRelativeTo(view);
            payments.setVisible(true);
            view.dispose();
        });

        // Privacy Policy
        view.getPrivacyButton().addActionListener(e -> {

            String policy =
                    "NEXACART - CUSTOMER PRIVACY POLICY\n\n"
                    + "YOUR PRIVACY MATTERS TO US\n\n"
                    + "At NexaCart, we respect your privacy and are committed "
                    + "to protecting your personal information.\n\n"
                    + "1. PERSONAL INFORMATION\n"
                    + "We collect your name, email address and phone number "
                    + "to manage your account and provide shopping services.\n\n"
                    + "2. INFORMATION SECURITY\n"
                    + "We take appropriate measures to protect your personal "
                    + "information from unauthorized access, misuse or disclosure.\n\n"
                    + "3. PASSWORD PROTECTION\n"
                    + "Your account password is private. Never share your password "
                    + "or login details with anyone.\n\n"
                    + "4. USE OF INFORMATION\n"
                    + "Your information is used to manage your account, process "
                    + "orders, provide customer support and improve your shopping experience.\n\n"
                    + "5. CUSTOMER PRIVACY\n"
                    + "We respect your personal information and do not intend "
                    + "to disclose it to unauthorized individuals.\n\n"
                    + "6. YOUR RESPONSIBILITY\n"
                    + "Please keep your account information updated and log out "
                    + "when using a shared device.\n\n"
                    + "THANK YOU FOR CHOOSING NEXACART!\n\n"
                    + "Your trust and privacy are important to us.\n\n"
                    + "NEXACART - SHOP SMART, SHOP SECURE.";

            javax.swing.JTextArea area =
                    new javax.swing.JTextArea(policy);

            area.setEditable(false);
            area.setLineWrap(true);
            area.setWrapStyleWord(true);
            area.setFont(new java.awt.Font("Segoe UI", 0, 14));
            area.setMargin(new java.awt.Insets(15, 15, 15, 15));

            javax.swing.JScrollPane scroll =
                    new javax.swing.JScrollPane(area);

            scroll.setPreferredSize(
                    new java.awt.Dimension(520, 430));

            JOptionPane.showMessageDialog(
                    view,
                    scroll,
                    "NexaCart - Customer Privacy Policy",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        // Customer Reviews Popup
        AdminProductReviewController reviewController =
                new AdminProductReviewController(view);

        view.getReviewsButton().addActionListener(e -> {
            reviewController.showReviews();
        });

        // Security intentionally has no action
    }
}
