
package controller;

import dao.UserDAO;
import view.ContinuewithGooglefram;
import view.LoginFram;
import view.SingnUpFram;

import javax.swing.JOptionPane;

public class ContinueWithGoogleController {

    private final ContinuewithGooglefram view;
    private final UserDAO userDAO;

    public ContinueWithGoogleController(ContinuewithGooglefram view) {

        this.view = view;
        this.userDAO = new UserDAO();

        // Use another account
        view.getUseAnotherAccountButton()
                .addActionListener(e -> showAnotherAccount());

        // Continue button
        view.getContinueButton()
                .addActionListener(e -> checkEmail());

        // Login button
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

        if (email.isEmpty()) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter your email address."
            );
            return;
        }

        if (!email.matches(
                "^[A-Za-z0-9][A-Za-z0-9._%+-]*@gmail\\.com$")) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter a valid Gmail address!"
            );
            return;
        }

        if (userDAO.emailExists(email)) {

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
    // NAVIGATION
    // =====================================

    private void openLogin() {

        new LoginFram().setVisible(true);
        view.dispose();
    }

    private void openSignup() {

        new SingnUpFram().setVisible(true);
        view.dispose();
    }
}
