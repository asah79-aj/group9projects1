
package controller;

import view.Settingforuser;
import view.SecurityForUser_S;
import view.Livechat_S;
import view.FeedbackFrame;
import view.Accountsettingforuserbutton_S;

import javax.swing.JOptionPane;

public class UserSettingsController {

    private final Settingforuser view;

    public UserSettingsController(Settingforuser view) {
        this.view = view;

        // SECURITY
        this.view.getSecurityButton()
                .addActionListener(e -> openSecurity());

        // LIVE CHAT
        this.view.getLivechatButton()
                .addActionListener(e -> openLiveChat());

        // FEEDBACK
        this.view.getFeedbackSuggestionButton()
                .addActionListener(e -> openFeedback());

        // ACCOUNT SETTINGS
        this.view.getAccountSettingsButton()
                .addActionListener(e -> openAccountSettings());

        // ADDRESS
        this.view.getAddressButton()
                .addActionListener(e -> openAccountSettings());

        // PAYMENT METHODS POPUP
        this.view.getPaymentMethodsButton()
                .addActionListener(e ->
                        PaymentMethodsPopup.showPaymentMethods(
                                this.view.getPaymentMethodsButton()
                        ));

        // NOTIFICATION BELL
        this.view.getNotificationButton()
                .addActionListener(e ->
                        NotificationPopup.showNotifications(
                                this.view.getNotificationButton()
                        ));

        // NOTIFICATION SETTINGS
        this.view.getNotificationsSettingsButton()
                .addActionListener(e ->
                        NotificationPopup.showNotificationSettings(
                                this.view.getNotificationsSettingsButton()
                        ));

        // HELP AND SUPPORT
        this.view.getHelpButton()
                .addActionListener(e -> openHelpSupport());
    }

    // OPEN SECURITY
    private void openSecurity() {
        new SecurityForUser_S().setVisible(true);
        view.dispose();
    }

    // OPEN LIVE CHAT
    private void openLiveChat() {
        new Livechat_S().setVisible(true);
        view.dispose();
    }

    // OPEN FEEDBACK
    private void openFeedback() {
        new FeedbackFrame().setVisible(true);
        view.dispose();
    }

    // OPEN ACCOUNT SETTINGS
    private void openAccountSettings() {
        new Accountsettingforuserbutton_S().setVisible(true);
        view.dispose();
    }

    // HELP AND SUPPORT POPUP
    private void openHelpSupport() {

        JOptionPane.showMessageDialog(
                view,
                "NEXACART - HELP & SUPPORT\n\n"
                + "Welcome to NexaCart Customer Support!\n\n"
                + "1. Live Chat\n"
                + "   Chat with NexaCart support.\n\n"
                + "2. Feedback & Suggestions\n"
                + "   Send your feedback and suggestions.\n\n"
                + "3. Orders\n"
                + "   Check your order history.\n\n"
                + "4. Delivery\n"
                + "   Get help with delivery information.\n\n"
                + "5. Payment Methods\n"
                + "   View available payment methods.\n\n"
                + "6. Returns & Refunds\n"
                + "   Get assistance with returns and refunds.",
                "Help & Support",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
