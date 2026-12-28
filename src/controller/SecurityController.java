
package controller;

import model.ChangePasswordModel;
import view.SecurityForUser_S;
import view.Settingforuser;

import javax.swing.JOptionPane;

public class SecurityController {

    private final SecurityForUser_S view;
    private final ChangePasswordModel model;

    public SecurityController(SecurityForUser_S view) {

        this.view = view;
        this.model = new ChangePasswordModel();

        // SUBMIT BUTTON
        this.view.getSubmitButton()
                .addActionListener(e -> changePassword());

        // CANCEL BUTTON
        this.view.getCancelButton()
                .addActionListener(e -> clearFields());

        // BACK BUTTON
        this.view.getBackButton()
                .addActionListener(e -> goBack());
    }

    // CHANGE PASSWORD
    private void changePassword() {

        String currentPassword =
                new String(view.getCurrentPasswordField().getPassword());

        String newPassword =
                new String(view.getNewPasswordField().getPassword());

        boolean success = model.changePassword(
                currentPassword,
                newPassword
        );

        if (success) {

            JOptionPane.showMessageDialog(
                    view,
                    "Your password has been changed successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    model.getErrorMessage(),
                    "Security Error",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    // CLEAR FIELDS
    private void clearFields() {

        view.getCurrentPasswordField().setText("");
        view.getNewPasswordField().setText("");
    }

    // BACK TO SETTINGS
    private void goBack() {

        new Settingforuser().setVisible(true);
        view.dispose();
    }
}
