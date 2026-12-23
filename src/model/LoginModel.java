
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

    // Check administrator login
    public boolean isAdmin(String email, String password) {

        return email != null
                && password != null
                && email.equalsIgnoreCase(ADMIN_EMAIL)
                && password.equals(ADMIN_PASSWORD);
    }

    // Check administrator email
    public boolean isAdminEmail(String email) {

        return email != null
                && email.equalsIgnoreCase(ADMIN_EMAIL);
    }

    // Check normal user login
    public User loginUser(String email, String password) {

        return userDAO.loginUser(email, password);
    }
}
