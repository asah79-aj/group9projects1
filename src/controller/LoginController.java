
package controller;

import model.LoginModel;
import model.User;
import model.UserSession;

import view.LoginFram;
import view.SingnUpFram;
import view.ContinuewithGooglefram;
import view.ForgotpasswordwithemailFram;
import view.Dashboardforadmin;
import view.Dashboardforuser;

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

        view.getRememberMeButton().addActionListener(e -> {
            rememberMe = !rememberMe;
            view.setRememberMeDisplay(rememberMe);
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String email = view.getEmail();
        String password = view.getPassword();

        if (!loginModel.areFieldsFilled(email, password)) {
            showMessage("Please enter email and password!");
            return;
        }

        email = email.trim();

        if (!loginModel.isValidEmail(email)) {
            showError("Please enter a valid email!");
            return;
        }

        // EXISTING HARDCODED ADMIN LOGIN
        if (loginModel.isAdminEmail(email)) {

            if (loginModel.isAdmin(email, password)) {

                UserSession.clearSession();

                showMessage("Hello Chief, Welcome to NexaCart!");

                new Dashboardforadmin().setVisible(true);
                view.dispose();

            } else {
                showError("Invalid email or password!");
            }

            return;
        }

        // DATABASE LOGIN
        User user = loginModel.loginUser(email, password);

        if (user == null) {
            showError("Invalid email or password!");
            return;
        }

        // CHECK ACCOUNT STATUS
        if (!"Active".equalsIgnoreCase(user.getStatus())) {
            showError("Your account is inactive. Please contact the administrator.");
            return;
        }

        // DATABASE ADMIN LOGIN
        if ("Admin".equalsIgnoreCase(user.getRole())) {

            UserSession.setCurrentUser(user);

            showMessage("Welcome Admin, " + user.getFullName() + "!");

            new Dashboardforadmin().setVisible(true);
            view.dispose();

            return;
        }

        // CUSTOMER LOGIN
        if ("Customer".equalsIgnoreCase(user.getRole())) {

            UserSession.setCurrentUser(user);

            showMessage("Welcome to NexaCart!");

            new Dashboardforuser().setVisible(true);
            view.dispose();

        } else {
            showError("Your account has an invalid role. Contact the administrator.");
        }
    }

    // OPEN GOOGLE LOGIN
    public void openGoogleLogin() {
        new ContinuewithGooglefram().setVisible(true);
        view.dispose();
    }

    // OPEN FORGOT PASSWORD
    public void openForgotPassword() {
        new ForgotpasswordwithemailFram().setVisible(true);
        view.dispose();
    }

    // OPEN SIGNUP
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
