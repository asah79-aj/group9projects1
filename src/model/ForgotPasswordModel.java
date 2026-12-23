
package model;

import dao.UserDAO;

public class ForgotPasswordModel {

    private final UserDAO userDAO;

    public ForgotPasswordModel() {
        userDAO = new UserDAO();
    }

    // Check whether password was used before
    public boolean isPasswordPreviouslyUsed(
            String email,
            String phone,
            String newPassword) {

        return userDAO.isPasswordPreviouslyUsed(
                email, phone, newPassword);
    }

    // Update password in database
    public boolean updatePassword(
            String email,
            String phone,
            String newPassword) {

        return userDAO.updatePassword(
                email, phone, newPassword);
    }
}
