
package controller;

import model.ForgotPasswordModel;

import view.Createnewpasswordfram;
import view.LoginFram;

import javax.swing.JOptionPane;

public class CreateNewPasswordController {

    private final Createnewpasswordfram view;
    private final ForgotPasswordModel forgotPasswordModel;

    public CreateNewPasswordController(
            Createnewpasswordfram view) {

        this.view = view;
        this.forgotPasswordModel = new ForgotPasswordModel();
    }

    // =====================================
    // RESET PASSWORD
    // =====================================

    public void resetPassword() {

        // CHECK OTP VERIFICATION
        if (!forgotPasswordModel.isOTPVerified()) {

            showError("Please verify your OTP first!");
            return;
        }

        // GET USER INFORMATION
        String email = forgotPasswordModel.getResetEmail();
        String phone = forgotPasswordModel.getResetPhone();

        if ((email == null || email.isEmpty())
                && (phone == null || phone.isEmpty())) {

            showError("User information not found!");
            return;
        }

        // GET PASSWORDS FROM VIEW
        String newPassword = view.getNewPassword();
        String confirmPassword = view.getConfirmPassword();

        // CHECK EMPTY FIELDS
        if (!forgotPasswordModel.arePasswordsFilled(
                newPassword, confirmPassword)) {

            showError("Please fill in both password fields!");
            return;
        }

        // VALIDATE PASSWORD STRENGTH
        if (!forgotPasswordModel.isValidPassword(newPassword)) {

            showError(
                    "Password must contain:\n"
                    + "- At least 8 characters\n"
                    + "- One uppercase letter\n"
                    + "- One lowercase letter\n"
                    + "- At least one number"
            );

            return;
        }

        // CHECK PASSWORD CONFIRMATION
        if (!forgotPasswordModel.passwordsMatch(
                newPassword, confirmPassword)) {

            showError("Passwords do not match!");
            return;
        }

        // PREVENT PASSWORD REUSE
        if (forgotPasswordModel.isPasswordPreviouslyUsed(
                email, phone, newPassword)) {

            showError(
                    "You cannot reuse your current or previous password!"
            );

            return;
        }

        // UPDATE PASSWORD IN DATABASE
        boolean updated = forgotPasswordModel.updatePassword(
                email, phone, newPassword
        );

        if (updated) {

            // CLEAR RESET SESSION
            forgotPasswordModel.clearResetSession();

            JOptionPane.showMessageDialog(
                    view,
                    "Password changed successfully!"
            );

            // OPEN LOGIN PAGE
            new LoginFram().setVisible(true);

            view.dispose();

        } else {

            showError(
                    "Password update failed. Please try again!"
            );
        }
    }

    // =====================================
    // RETURN TO LOGIN
    // =====================================

    public void openLogin() {

        forgotPasswordModel.clearResetSession();

        new LoginFram().setVisible(true);

        view.dispose();
    }

    // =====================================
    // ERROR MESSAGE
    // =====================================

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                view,
                message,
                "Password Reset",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
