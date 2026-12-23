
package controller;

import model.LoginModel;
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
    private final LoginModel loginModel;

    private boolean rememberMe = false;

    public LoginController(LoginFram view) {

        this.view = view;
        this.loginModel = new LoginModel();

        // Remember Me
        view.getRememberMeButton().addActionListener(e -> {
            rememberMe = !rememberMe;
            view.setRememberMeDisplay(rememberMe);
        });
    }

    // =====================================
    // LOGIN BUTTON
    // =====================================

    @Override
    public void actionPerformed(ActionEvent e) {

        String email = view.getEmail();
        String password = view.getPassword();

        // Check empty fields
        if (email == null || email.isEmpty()
                || password == null || password.isEmpty()) {

            showMessage("Please enter email and password!");
            return;
        }

        // Validate email
        if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            showError("Please enter a valid email!");
            return;
        }

        // ADMIN LOGIN
        if (loginModel.isAdminEmail(email)) {

            if (loginModel.isAdmin(email, password)) {

                showMessage("Hello Chief, Welcome to NexaCart!");

            } else {

                showError("Invalid email or password!");
            }

            return;
        }

        // NORMAL USER LOGIN
        User user = loginModel.loginUser(email, password);

        if (user != null) {

            showMessage("Welcome to NexaCart!");

        } else {

            showError("Invalid email or password!");
        }
    }

    // =====================================
    // GOOGLE NAVIGATION
    // =====================================

    public void openGoogleLogin() {

        new ContinuewithGooglefram().setVisible(true);
        view.dispose();
    }

    // =====================================
    // FORGOT PASSWORD NAVIGATION
    // =====================================

    public void openForgotPassword() {

        new ForgotpasswordwithemailFram().setVisible(true);
        view.dispose();
    }

    // =====================================
    // SIGNUP NAVIGATION
    // =====================================

    public void openSignup() {

        new SingnUpFram().setVisible(true);
        view.dispose();
    }

    // =====================================
    // SUCCESS MESSAGE
    // =====================================

    private void showMessage(String message) {

        JOptionPane.showMessageDialog(view, message);
    }

    // =====================================
    // ERROR MESSAGE
    // =====================================

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                view,
                message,
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
