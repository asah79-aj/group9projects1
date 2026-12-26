
package model;

import dao.UserDAO;

public class ChangePasswordModel {

    private final UserDAO userDAO;
    private String errorMessage;

    public ChangePasswordModel() {
        userDAO = new UserDAO();
    }

    public boolean changePassword(
            String currentPassword,
            String newPassword) {

        errorMessage = null;

        // CHECK LOGIN SESSION
        User user = UserSession.getCurrentUser();

        if (user == null) {
            errorMessage = "Please log in first!";
            return false;
        }

        int userId = user.getId();

        // CHECK EMPTY FIELDS
        if (currentPassword == null || currentPassword.isEmpty()
                || newPassword == null || newPassword.isEmpty()) {

            errorMessage = "Please fill in all password fields!";
            return false;
        }

        // CHECK CURRENT PASSWORD
        if (!userDAO.verifyCurrentPassword(userId, currentPassword)) {
            errorMessage = "Current password is incorrect!";
            return false;
        }

        // CHECK PASSWORD LENGTH
        if (newPassword.length() < 8 || newPassword.length() > 30) {
            errorMessage = "Password must be between 8 and 30 characters!";
            return false;
        }

        // CHECK PASSWORD REQUIREMENTS
        if (!newPassword.matches(".*[A-Z].*")
                || !newPassword.matches(".*[a-z].*")) {

            errorMessage = "Password must contain uppercase and lowercase letters!";
            return false;
        }

        if (!newPassword.matches(".*[0-9].*")) {
            errorMessage = "Password must contain at least one number!";
            return false;
        }

        if (!newPassword.matches(".*[^a-zA-Z0-9].*")) {
            errorMessage = "Password must contain at least one special character!";
            return false;
        }

        // CHECK PREVIOUS PASSWORD
        if (userDAO.isPasswordPreviouslyUsed(
                user.getEmail(),
                user.getPhone(),
                newPassword)) {

            errorMessage = "You cannot reuse an old password!";
            return false;
        }

        // UPDATE PASSWORD
        boolean updated = userDAO.updatePassword(
                user.getEmail(),
                user.getPhone(),
                newPassword);

        if (!updated) {
            errorMessage = "Password update failed. Please try again!";
            return false;
        }

        user.setPassword(newPassword);
        UserSession.setCurrentUser(user);

        return true;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
