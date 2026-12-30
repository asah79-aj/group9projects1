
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
            new ADMINPROFILE().setVisible(true);
        });

        // Address
        view.getAddressButton().addActionListener(e -> {
            new ADMINPROFILE().setVisible(true);
        });

        // Notifications popup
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
            new PaymentsADMIN().setVisible(true);
        });

        
// Privacy Policy Popup
view.getPrivacyButton().addActionListener(e -> {

    String privacyPolicy =
        "NEXACART - CUSTOMER PRIVACY POLICY\n\n"
        + "YOUR PRIVACY MATTERS TO US\n\n"
        + "At NexaCart, we respect your privacy and are committed "
        + "to protecting your personal information. We want every "
        + "customer to feel safe and secure while using our online "
        + "shopping application.\n\n"

        + "1. PERSONAL INFORMATION\n"
        + "We collect information such as your name, email address "
        + "and phone number to manage your account and provide "
        + "shopping services.\n\n"

        + "2. INFORMATION SECURITY\n"
        + "We take appropriate measures to protect your personal "
        + "information from unauthorized access, misuse or disclosure.\n\n"

        + "3. PASSWORD PROTECTION\n"
        + "Your account password is private. Never share your password "
        + "or login details with anyone.\n\n"

        + "4. USE OF INFORMATION\n"
        + "Your information is used to manage your account, process "
        + "orders, provide customer support and improve your shopping "
        + "experience.\n\n"

        + "5. CUSTOMER PRIVACY\n"
        + "We respect your personal information and do not intend to "
        + "disclose it to unauthorized individuals.\n\n"

        + "6. YOUR RESPONSIBILITY\n"
        + "Please keep your account information updated and log out "
        + "when using a shared device.\n\n"

        + "THANK YOU FOR CHOOSING NEXACART!\n\n"
        + "Your trust and privacy are important to us. We are committed "
        + "to providing you with a safe and reliable shopping experience.\n\n"

        + "NEXACART - SHOP SMART, SHOP SECURE.";

    javax.swing.JTextArea textArea =
        new javax.swing.JTextArea(privacyPolicy);

    textArea.setEditable(false);
    textArea.setLineWrap(true);
    textArea.setWrapStyleWord(true);
    textArea.setFont(new java.awt.Font("Segoe UI", 0, 14));
    textArea.setBackground(java.awt.Color.WHITE);
    textArea.setMargin(new java.awt.Insets(15, 15, 15, 15));

    javax.swing.JScrollPane scrollPane =
        new javax.swing.JScrollPane(textArea);

    scrollPane.setPreferredSize(
        new java.awt.Dimension(520, 430)
    );

    JOptionPane.showMessageDialog(
        view,
        scrollPane,
        "NexaCart - Customer Privacy Policy",
        JOptionPane.INFORMATION_MESSAGE
    );
});


        // Security button intentionally has no action
    }
}
