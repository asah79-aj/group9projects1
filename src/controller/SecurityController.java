
package controller;

import view.SecurityForUser_S;

public class SecurityController {

    private final SecurityForUser_S view;

    public SecurityController(SecurityForUser_S view) {
        this.view = view;

        this.view.getCancelButton()
                .addActionListener(e -> clearFields());

        this.view.getBackButton()
                .addActionListener(e -> goBack());
    }

    private void clearFields() {
        view.getCurrentPasswordField().setText("");
        view.getNewPasswordField().setText("");
    }

    private void goBack() {
        new view.Settingforuser().setVisible(true);
        view.dispose();
    }
}
