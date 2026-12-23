
package model;

import dao.UserDAO;

public class LoginModel {

    private final UserDAO userDAO;

    private static final String ADMIN_EMAIL =
            "onlineshoppingnexcart@gmail.com";

    private static final String ADMIN_PASSWORD =
            "Group9@nexacart";

    public LoginModel() {
        userDAO = new UserDAO();
    }

    // CHECK EMPTY FIELDS
    public boolean areFieldsFilled(String email, String password) {

        return email != null && !email.trim().isEmpty()
                && password != null && !password.isEmpty();
    }

    // VALIDATE EMAIL FORMAT
    public boolean isValidEmail(String email) {

        return email != null
                && email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    // CHECK ADMINISTRATOR EMAIL
    public boolean isAdminEmail(String email) {

        return email != null
                && email.equalsIgnoreCase(ADMIN_EMAIL);
    }

    // CHECK ADMINISTRATOR LOGIN
    public boolean isAdmin(String email, String password) {

        return email != null
                && password != null
                && email.equalsIgnoreCase(ADMIN_EMAIL)
                && password.equals(ADMIN_PASSWORD);
    }

    // CHECK NORMAL USER LOGIN
    public User loginUser(String email, String password) {

        return userDAO.loginUser(email, password);
    }
}
