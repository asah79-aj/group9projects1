
package controller;

import model.ForgotPasswordModel;
import view.Createnewpasswordfram;
import view.LoginFram;

import javax.swing.JOptionPane;

public class CreateNewPasswordController {

    private final Createnewpasswordfram view;
    private final ForgotPasswordModel forgotPasswordModel;

    public CreateNewPasswordController(Createnewpasswordfram view) {

        this.view = view;
        this.forgotPasswordModel = new ForgotPasswordModel();
    }

    // Reset password
    public void resetPassword() {

        // Check OTP verification
        if (!PasswordResetSession.isVerified()) {
            JOptionPane.showMessageDialog(view,
                    "Please verify your OTP first!");
            return;
        }

        // Get user information
        String email = PasswordResetSession.getEmail();
        String phone = PasswordResetSession.getPhone();

        if (email == null && phone == null) {
            JOptionPane.showMessageDialog(view,
                    "User information not found!");
            return;
        }

        // Get passwords from View
        String newPassword = view.getNewPassword();
        String confirmPassword = view.getConfirmPassword();

        // Check empty fields
        if (newPassword.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(view,
                    "Please fill in both password fields!");
            return;
        }

        // Validate password strength
        if (!newPassword.matches(
                "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9]).{8,}$")) {

            JOptionPane.showMessageDialog(view,
                    "Password must contain:\n"
                    + "- At least 8 characters\n"
                    + "- One uppercase letter\n"
                    + "- One lowercase letter\n"
                    + "- At least one number");
            return;
        }

        // Check password confirmation
        if (!newPassword.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(view,
                    "Passwords do not match!");
            return;
        }

        // Prevent password reuse
        if (forgotPasswordModel.isPasswordPreviouslyUsed(
                email, phone, newPassword)) {

            JOptionPane.showMessageDialog(view,
                    "You cannot reuse your current or previous password!");
            return;
        }

        // Update password in database
        boolean updated = forgotPasswordModel.updatePassword(
                email, phone, newPassword);

        if (updated) {

            PasswordResetSession.clear();

            JOptionPane.showMessageDialog(view,
                    "Password changed successfully!");

            new LoginFram().setVisible(true);
            view.dispose();

        } else {

            JOptionPane.showMessageDialog(view,
                    "Password update failed. Please try again!");
        }
    }

    // Return to Login
    public void openLogin() {

        PasswordResetSession.clear();

        new LoginFram().setVisible(true);
        view.dispose();
    }
}
