
package controller;

import model.ForgotPasswordModel;

import view.ForgotpasswordwithemailFram;
import view.LoginFram;
import view.Forgetpasswordwithphonenumberfram;
import view.Verifycodeinemailfram;

import javax.swing.JOptionPane;
import java.awt.Color;

public class ForgotPasswordEmailController {

    private final ForgotpasswordwithemailFram view;
    private final ForgotPasswordModel forgotPasswordModel;

    public ForgotPasswordEmailController(
            ForgotpasswordwithemailFram view) {

        this.view = view;
        this.forgotPasswordModel = new ForgotPasswordModel();
    }

    // =====================================
    // OPEN LOGIN PAGE
    // =====================================

    public void openLogin() {

        new LoginFram().setVisible(true);
        view.dispose();
    }

    // =====================================
    // OPEN PHONE RECOVERY PAGE
    // =====================================

    public void openPhoneRecovery() {

        new Forgetpasswordwithphonenumberfram().setVisible(true);
        view.dispose();
    }

    // =====================================
    // SELECT EMAIL RECOVERY
    // =====================================

    public void selectEmailRecovery() {

        view.getEmailAddressField().setEnabled(true);

        view.getEmailButton().setBackground(
                new Color(0, 153, 255)
        );

        view.getPhoneNumberButton().setBackground(
                new Color(240, 240, 240)
        );
    }

    // =====================================
    // SEND EMAIL OTP
    // =====================================

    public void sendCode() {

        String email = view.getEmailAddressField()
                .getText().trim();

        // CHECK EMPTY EMAIL
        if (email.isEmpty()) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter your email address!"
            );

            return;
        }

        // VALIDATE GMAIL
        if (!forgotPasswordModel.isValidGmail(email)) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter a valid Gmail address!",
                    "Invalid Email",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // CHECK REGISTERED EMAIL
        if (!forgotPasswordModel.emailExists(email)) {

            JOptionPane.showMessageDialog(
                    view,
                    "This email is not registered!",
                    "Email Not Found",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // GENERATE AND SEND OTP
        boolean sent = forgotPasswordModel.sendEmailOTP(email);

        if (sent) {

            JOptionPane.showMessageDialog(
                    view,
                    "A 6-digit verification code has been sent to your email."
                    + "\nPlease check your inbox."
            );

            new Verifycodeinemailfram().setVisible(true);
            view.dispose();

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    "Unable to send the verification code."
                    + "\nPlease check your internet connection and try again.",
                    "OTP Sending Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
