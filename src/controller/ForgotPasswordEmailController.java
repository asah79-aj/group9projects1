
package controller;

import model.ForgotPasswordModel;

import view.ForgotpasswordwithemailFram;
import view.LoginFram;
import view.Forgetpasswordwithphonenumberfram;
import view.Verifycodeinemailfram;

import javax.swing.JOptionPane;

public class ForgotPasswordEmailController {

    private final ForgotpasswordwithemailFram view;
    private final ForgotPasswordModel forgotPasswordModel;

    public ForgotPasswordEmailController(
            ForgotpasswordwithemailFram view) {

        this.view = view;
        this.forgotPasswordModel = new ForgotPasswordModel();
    }

    // OPEN LOGIN PAGE
    public void openLogin() {

        new LoginFram().setVisible(true);
        view.dispose();
    }

    // OPEN PHONE RECOVERY PAGE
    public void openPhoneRecovery() {

        new Forgetpasswordwithphonenumberfram().setVisible(true);
        view.dispose();
    }

    // SELECT EMAIL RECOVERY
    public void selectEmailRecovery() {

        view.getEmailAddressField().setEnabled(true);

        view.getEmailButton().setBackground(
                new java.awt.Color(0, 153, 255));

        view.getPhoneNumberButton().setBackground(
                new java.awt.Color(240, 240, 240));
    }

    // SEND EMAIL OTP
    public void sendCode() {

        String email = view.getEmailAddressField()
                .getText().trim();

        if (email.isEmpty()) {

            JOptionPane.showMessageDialog(view,
                    "Please enter your email address!");
            return;
        }

        if (!forgotPasswordModel.isValidGmail(email)) {

            JOptionPane.showMessageDialog(view,
                    "Please enter a valid Gmail address!");
            return;
        }

        // CHECK REGISTERED EMAIL
        if (!forgotPasswordModel.emailExists(email)) {

            JOptionPane.showMessageDialog(view,
                    "This email is not registered!");
            return;
        }

        // GENERATE AND SEND OTP THROUGH MODEL
        boolean sent = forgotPasswordModel.sendEmailOTP(email);

        if (sent) {

            JOptionPane.showMessageDialog(view,
                    "A 6-digit verification code has been sent to your email."
                    + "\nPlease check your inbox.");

            new Verifycodeinemailfram().setVisible(true);
            view.dispose();

        } else {

            JOptionPane.showMessageDialog(view,
                    "Unable to send the verification code."
                    + "\nPlease check your internet connection and try again.");
        }
    }
}
