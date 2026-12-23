
package model;

import dao.UserDAO;

public class ContinueWithGoogleModel {

    private final UserDAO userDAO;

    public ContinueWithGoogleModel() {
        userDAO = new UserDAO();
    }

    // VALIDATE GMAIL
    public boolean isValidGmail(String email) {

        return email != null
                && email.matches(
                "^[A-Za-z0-9][A-Za-z0-9._%+-]*@gmail\\.com$");
    }

    // CHECK REGISTERED EMAIL
    public boolean emailExists(String email) {

        if (!isValidGmail(email)) {
            return false;
        }

        return userDAO.emailExists(email);
    }
}
