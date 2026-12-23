
package controller;

import dao.UserDAO;
import model.User;
import view.LoginFram;
import view.SingnUpFram;
import view.ContinuewithGooglefram;
import view.ForgotpasswordwithemailFram;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class LoginController implements ActionListener {

    private final LoginFram view;
    private final UserDAO userDAO;

    private boolean rememberMe = false;

    private static final String ADMIN_EMAIL =
            "onlineshoppingnexcart@gmail.com";

    private static final String ADMIN_PASSWORD =
            "Group9@nexacart";

    public LoginController(LoginFram view) {

        this.view = view;
        this.userDAO = new UserDAO();

        // Remember Me
        view.getRememberMeButton().addActionListener(e -> {
            rememberMe = !rememberMe;
            view.setRememberMeDisplay(rememberMe);
        });
    }

    // LOGIN BUTTON
    @Override
    public void actionPerformed(ActionEvent e) {

        String email = view.getEmail();
        String password = view.getPassword();

        if (email == null || email.isEmpty()
                || password == null || password.isEmpty()) {

            showMessage("Please enter email and password!");
            return;
        }

        if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            showError("Please enter a valid email!");
            return;
        }

        // ADMIN LOGIN
        if (email.equalsIgnoreCase(ADMIN_EMAIL)) {

            if (password.equals(ADMIN_PASSWORD)) {

                showMessage("Hello Chief, Welcome to NexaCart!");

            } else {

                showError("Invalid email or password!");
            }

            return;
        }

        // NORMAL USER LOGIN
        User user = userDAO.loginUser(email, password);

        if (user != null) {

            showMessage("Welcome to NexaCart!");

        } else {

            showError("Invalid email or password!");
        }
    }

    // GOOGLE NAVIGATION
    public void openGoogleLogin() {

        new ContinuewithGooglefram().setVisible(true);
        view.dispose();
    }

    // FORGOT PASSWORD NAVIGATION
    public void openForgotPassword() {

        new ForgotpasswordwithemailFram().setVisible(true);
        view.dispose();
    }

    // SIGNUP NAVIGATION
    public void openSignup() {

        new SingnUpFram().setVisible(true);
        view.dispose();
    }

    private void showMessage(String message) {

        JOptionPane.showMessageDialog(view, message);
    }

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                view,
                message,
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
