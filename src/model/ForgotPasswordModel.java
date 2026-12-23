
package model;

import dao.UserDAO;

public class ForgotPasswordModel {

    private final UserDAO userDAO;

    public ForgotPasswordModel() {
        userDAO = new UserDAO();
    }

    // CHECK REGISTERED EMAIL
    public boolean emailExists(String email) {
        return userDAO.emailExists(email);
    }

    // CHECK REGISTERED PHONE
    public boolean phoneExists(String phone) {
        return userDAO.phoneExists(phone);
    }

    // CHECK PASSWORD HISTORY
    public boolean isPasswordPreviouslyUsed(
            String email, String phone, String newPassword) {

        return userDAO.isPasswordPreviouslyUsed(
                email, phone, newPassword);
    }

    // UPDATE PASSWORD
    public boolean updatePassword(
            String email, String phone, String newPassword) {

        return userDAO.updatePassword(
                email, phone, newPassword);
    }

    // VALIDATE GMAIL
    public boolean isValidGmail(String email) {

        return email != null
                && email.matches(
                "^[A-Za-z0-9][A-Za-z0-9._%+-]*@gmail\\.com$");
    }

    // GENERATE AND SEND EMAIL OTP
    public boolean sendEmailOTP(String email) {

        if (!isValidGmail(email)) {
            return false;
        }

        String otp = PasswordResetSession.generateEmailOTP(email);

        boolean sent = EmailService.sendOTP(email, otp);

        if (!sent) {
            PasswordResetSession.clear();
        }

        return sent;
    }

    // VALIDATE NEPAL PHONE NUMBER
    public boolean isValidPhone(String phone) {

        return phone != null && phone.matches("[0-9]{10}");
    }

    // GENERATE PHONE OTP
    public String generatePhoneOTP(String phone) {

        if (!isValidPhone(phone)) {
            return null;
        }

        return PasswordResetSession.generatePhoneOTP(phone);
    }

    // CHECK OTP VERIFICATION
    public boolean isOTPVerified() {
        return PasswordResetSession.isVerified();
    }

    // GET RESET EMAIL
    public String getResetEmail() {
        return PasswordResetSession.getEmail();
    }

    // GET RESET PHONE
    public String getResetPhone() {
        return PasswordResetSession.getPhone();
    }

    // CLEAR RESET SESSION
    public void clearResetSession() {
        PasswordResetSession.clear();
    }

    // VALIDATE PASSWORD STRENGTH
    public boolean isValidPassword(String password) {

        return password != null
                && password.matches(
                "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9]).{8,}$");
    }

    // CHECK EMPTY PASSWORDS
    public boolean arePasswordsFilled(
            String password, String confirmPassword) {

        return password != null
                && confirmPassword != null
                && !password.isEmpty()
                && !confirmPassword.isEmpty();
    }

    // CHECK PASSWORD MATCH
    public boolean passwordsMatch(
            String password, String confirmPassword) {

        return password != null
                && password.equals(confirmPassword);
    }
}
