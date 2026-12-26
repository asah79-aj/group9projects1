
package controller;

import model.ContinueWithGoogleModel;

import view.ContinuewithGooglefram;
import view.LoginFram;
import view.SingnUpFram;

import javax.swing.JOptionPane;

public class ContinueWithGoogleController {

    private final ContinuewithGooglefram view;
    private final ContinueWithGoogleModel model;

    public ContinueWithGoogleController(
            ContinuewithGooglefram view) {

        this.view = view;
        this.model = new ContinueWithGoogleModel();

        // USE ANOTHER ACCOUNT BUTTON
        view.getUseAnotherAccountButton()
                .addActionListener(e -> showAnotherAccount());

        // CONTINUE BUTTON
        view.getContinueButton()
                .addActionListener(e -> checkEmail());

        // LOGIN BUTTON
        view.getLoginButton()
                .addActionListener(e -> openLogin());
    }

    // =====================================
    // SHOW ANOTHER ACCOUNT INPUT
    // =====================================

    private void showAnotherAccount() {

        view.showAnotherAccountInput();
    }

    // =====================================
    // CHECK EMAIL
    // =====================================

    private void checkEmail() {

        String email = view.getAnotherEmailField()
                .getText().trim();

        // CHECK EMPTY EMAIL
        if (email.isEmpty()) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter your email address."
            );

            return;
        }

        // VALIDATE GMAIL
        if (!model.isValidGmail(email)) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter a valid Gmail address!",
                    "Invalid Email",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // CHECK EMAIL IN DATABASE
        if (model.emailExists(email)) {

            JOptionPane.showMessageDialog(
                    view,
                    "Email found! Please log in to your NexaCart account."
            );

            openLogin();

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    "This email is not registered. "
                    + "Please create a NexaCart account."
            );

            openSignup();
        }
    }

    // =====================================
    // OPEN LOGIN
    // =====================================

    private void openLogin() {

        new LoginFram().setVisible(true);
        view.dispose();
    }

    // =====================================
    // OPEN SIGNUP
    // =====================================

    private void openSignup() {

        new SingnUpFram().setVisible(true);
        view.dispose();
    }
}
