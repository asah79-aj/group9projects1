
package model;

import dao.UserDAO;

public class ForgotPasswordModel {

    private final UserDAO userDAO;

    public ForgotPasswordModel() {
        userDAO = new UserDAO();
    }

    // Check whether email is registered
    public boolean emailExists(String email) {
        return userDAO.emailExists(email);
    }

    // Check whether phone number is registered
    public boolean phoneExists(String phone) {
        return userDAO.phoneExists(phone);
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
