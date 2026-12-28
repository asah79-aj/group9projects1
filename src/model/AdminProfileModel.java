
package model;

import dao.AdminProfileDAO;
import java.util.regex.Pattern;

public class AdminProfileModel {

    private final AdminProfileDAO dao = new AdminProfileDAO();

    private String errorMessage;

    public String getErrorMessage() {
        return errorMessage;
    }

    // LOAD ADMIN PROFILE
    public AdminProfileDAO.AdminProfile loadProfile(int adminId) {

        if (adminId <= 0) {
            errorMessage = "Invalid admin session.";
            return null;
        }

        AdminProfileDAO.AdminProfile admin = dao.getAdminById(adminId);

        if (admin == null) {
            errorMessage = "Admin profile not found.";
        }

        return admin;
    }

    // VALIDATE AND UPDATE ADMIN DETAILS
    public boolean updateProfile(
            int adminId,
            String name,
            String email,
            String phone) {

        name = name == null ? "" : name.trim();
        email = email == null ? "" : email.trim();
        phone = phone == null ? "" : phone.trim();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            errorMessage = "All fields are required.";
            return false;
        }

        if (!Pattern.matches("[a-zA-Z ]{2,60}", name)) {
            errorMessage = "Enter a valid full name.";
            return false;
        }

        if (!Pattern.matches("^[A-Za-z0-9._%+-]+@gmail\\.com$", email)) {
            errorMessage = "Enter a valid Gmail address.";
            return false;
        }

        if (!Pattern.matches("\\+977[0-9]{10}", phone.replace(" ", ""))) {
            errorMessage = "Enter a valid Nepal phone number (+977 followed by 10 digits).";
            return false;
        }

        boolean updated = dao.updateAdmin(adminId, name, email, phone);

        if (!updated) {
            errorMessage = dao.getErrorMessage();
            return false;
        }

        return true;
    }

    // SAVE PROFILE PHOTO
    public boolean saveProfilePhoto(int adminId, byte[] photo) {

        if (adminId <= 0 || photo == null || photo.length == 0) {
            errorMessage = "Invalid profile photo.";
            return false;
        }

        return dao.saveProfilePicture(adminId, photo);
    }

    // REMOVE PROFILE PHOTO
    public boolean removeProfilePhoto(int adminId) {

        if (adminId <= 0) {
            errorMessage = "Invalid admin account.";
            return false;
        }

        return dao.removeProfilePicture(adminId);
    }

    // GET PROFILE PHOTO
    public byte[] getProfilePhoto(int adminId) {
        return dao.getProfilePicture(adminId);
    }
}
