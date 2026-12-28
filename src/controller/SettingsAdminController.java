
package controller;

import view.SettingsAdmin;
import view.ADMINPROFILE;

import dao.RecentOrderDAO;
import dao.RecentPaymentDAO;

import model.RecentOrderModel;
import model.RecentPaymentModel;

import javax.swing.JOptionPane;
import java.sql.SQLException;

public class SettingsAdminController {

    private final SettingsAdmin view;
    private ADMINPROFILE adminProfile;

    public SettingsAdminController(SettingsAdmin view) {

        this.view = view;

        // Account Settings
        view.getAccountSettingsButton().addActionListener(e ->
                openAdminProfile());

        // Address
        view.getAddressButton().addActionListener(e ->
                openAdminProfile());

        // Security
        view.getSecurityButton().addActionListener(e ->
                openSettings("Security"));

        // Notifications - Latest customer order
        view.getNotificationsButton().addActionListener(e ->
                showRecentOrder());

        // Payment Methods - Latest customer payment
        view.getPaymentMethodsButton().addActionListener(e ->
                showLatestPayment());

        // Privacy
        view.getPrivacyButton().addActionListener(e ->
                openSettings("Privacy"));
    }

    // Open Admin Profile
    private void openAdminProfile() {

        if (adminProfile != null && adminProfile.isDisplayable()) {
            adminProfile.setVisible(true);
            adminProfile.toFront();
            return;
        }

        adminProfile = new ADMINPROFILE();

        adminProfile.addWindowListener(
            new java.awt.event.WindowAdapter() {

                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {
                    adminProfile = null;
                }
            }
        );

        adminProfile.setVisible(true);
    }

    // Show Latest Customer Order
    private void showRecentOrder() {

        try {

            RecentOrderDAO dao = new RecentOrderDAO();

            RecentOrderModel order = dao.getLatestOrder();

            if (order == null) {

                JOptionPane.showMessageDialog(
                    view,
                    "No recent orders found.",
                    "NexaCart Notifications",
                    JOptionPane.INFORMATION_MESSAGE
                );

                return;
            }

            String details =
                "RECENT CUSTOMER ORDER\n\n" +
                "Order ID: " + order.getOrderId() + "\n" +
                "Customer: " + order.getCustomerName() + "\n" +
                "Email: " + order.getCustomerEmail() + "\n" +
                "Product: " + order.getProductName() + "\n" +
                "Quantity: " + order.getQuantity() + "\n" +
                "Total Amount: Rs. " +
                    order.getTotalAmount().toPlainString() + "\n" +
                "Order Status: " + order.getOrderStatus() + "\n" +
                "Order Date: " + order.getOrderDate();

            JOptionPane.showMessageDialog(
                view,
                details,
                "NexaCart - Latest Order",
                JOptionPane.INFORMATION_MESSAGE
            );

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                view,
                "Could not load recent order.\n" + ex.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Show Latest Customer Payment
    private void showLatestPayment() {

        try {

            RecentPaymentDAO dao = new RecentPaymentDAO();

            RecentPaymentModel payment = dao.getLatestPayment();

            if (payment == null) {

                JOptionPane.showMessageDialog(
                    view,
                    "No payment records found.",
                    "NexaCart Payment Methods",
                    JOptionPane.INFORMATION_MESSAGE
                );

                return;
            }

            String details =
                "LATEST CUSTOMER PAYMENT\n\n" +
                "Payment ID: " + payment.getPaymentId() + "\n" +
                "Order ID: " + payment.getOrderId() + "\n" +
                "Customer: " + payment.getCustomerName() + "\n" +
                "Payment Method: " + payment.getPaymentMethod() + "\n" +
                "Transaction ID: " + payment.getTransactionId() + "\n" +
                "Payment Status: " + payment.getPaymentStatus() + "\n" +
                "Amount: Rs. " +
                    payment.getAmount().toPlainString() + "\n" +
                "Payment Date: " + payment.getPaymentDate();

            JOptionPane.showMessageDialog(
                view,
                details,
                "NexaCart - Latest Payment",
                JOptionPane.INFORMATION_MESSAGE
            );

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                view,
                "Could not load payment details.\n" + ex.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
// Show NexaCart Privacy Policy Popup
private void openSettings(String pageName) {

    if (pageName.equals("Privacy")) {

        javax.swing.JTextArea policyText =
                new javax.swing.JTextArea(
            "NEXACART – CUSTOMER PRIVACY POLICY\n\n" +

            "Your Privacy Matters to Us\n\n" +

            "At NexaCart, we respect your privacy and are committed " +
            "to protecting your personal information. We want every " +
            "customer to feel safe and secure while using our online " +
            "shopping application.\n\n" +

            "1. Personal Information\n" +
            "We collect information such as your name, email address " +
            "and phone number to manage your account and provide " +
            "shopping services.\n\n" +

            "2. Information Security\n" +
            "We take appropriate measures to protect your personal " +
            "information from unauthorized access, misuse or disclosure.\n\n" +

            "3. Password Protection\n" +
            "Your account password is private. Never share your " +
            "password or login details with anyone.\n\n" +

            "4. Use of Information\n" +
            "Your information is used to manage your account, process " +
            "orders, provide customer support and improve your " +
            "shopping experience.\n\n" +

            "5. Customer Privacy\n" +
            "We respect your personal information and do not intend " +
            "to disclose it to unauthorized individuals.\n\n" +

            "6. Your Responsibility\n" +
            "Please keep your account information updated and log " +
            "out when using a shared device.\n\n" +

            "Thank You for Choosing NexaCart!\n\n" +

            "Your trust and privacy are important to us. We are " +
            "committed to providing you with a safe and reliable " +
            "shopping experience.\n\n" +

            "NexaCart – Shop Smart, Shop Secure."
        );

        policyText.setEditable(false);
        policyText.setLineWrap(true);
        policyText.setWrapStyleWord(true);
        policyText.setFont(
                new java.awt.Font("Arial", java.awt.Font.PLAIN, 13)
        );
        policyText.setCaretPosition(0);

        javax.swing.JScrollPane scrollPane =
                new javax.swing.JScrollPane(policyText);

        scrollPane.setPreferredSize(
                new java.awt.Dimension(480, 500)
        );

        JOptionPane.showMessageDialog(
                view,
                scrollPane,
                "NexaCart - Customer Privacy Policy",
                JOptionPane.INFORMATION_MESSAGE
        );

    } else {

        JOptionPane.showMessageDialog(
                view,
                pageName + " page will be connected next.",
                pageName,
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
}