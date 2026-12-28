
package model;

import dao.UserDAO;

public class UserProfileModel {

    private final UserDAO userDAO;
    private String errorMessage;

    public UserProfileModel() {
        userDAO = new UserDAO();
    }

    // LOAD LOGGED-IN USER PROFILE
    public User loadProfile() {

        User currentUser = UserSession.getCurrentUser();

        if (currentUser == null) {
            errorMessage = "No user is currently logged in!";
            return null;
        }

        User user = userDAO.getUserProfile(currentUser.getId());

        if (user == null) {
            errorMessage = "Unable to load profile information!";
            return null;
        }

        // UPDATE CURRENT SESSION
        UserSession.setCurrentUser(user);

        return user;
    }

    // VALIDATE AND UPDATE PROFILE
    public boolean updateProfile(
            String fullName,
            String email,
            String phone,
            String deliveryAddress) {

        errorMessage = null;

        User currentUser = UserSession.getCurrentUser();

        if (currentUser == null) {
            errorMessage = "Please log in first!";
            return false;
        }

        // CHECK EMPTY FIELDS
        if (fullName == null || fullName.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || phone == null || phone.trim().isEmpty()
                || deliveryAddress == null
                || deliveryAddress.trim().isEmpty()) {

            errorMessage = "Please fill in all profile fields!";
            return false;
        }

        fullName = fullName.trim();
        email = email.trim().toLowerCase();
        phone = phone.trim();
        deliveryAddress = deliveryAddress.trim();

        // VALIDATE NAME
        if (!fullName.matches("[a-zA-Z ]+")) {
            errorMessage = "Name must contain only letters and spaces!";
            return false;
        }

        // VALIDATE GMAIL
        if (!email.matches(
                "^[A-Za-z0-9._%+-]+@gmail\\.com$")) {

            errorMessage = "Please enter a valid Gmail address!";
            return false;
        }

        // VALIDATE NEPALI PHONE NUMBER
        String digits = phone.replaceAll("[^0-9]", "");

        if (digits.startsWith("977") && digits.length() == 13) {
            digits = digits.substring(3);
        }

        if (!digits.matches("[0-9]{10}")) {
            errorMessage = "Please enter a valid 10-digit phone number!";
            return false;
        }

        // UPDATE DATABASE
        boolean updated = userDAO.updateUserProfile(
                currentUser.getId(),
                fullName,
                email,
                phone,
                deliveryAddress
        );

        if (!updated) {
            errorMessage =
                    "Profile update failed. Email may already be in use "
                    + "or a database error occurred!";
            return false;
        }

        // UPDATE CURRENT SESSION DATA
        currentUser.setFullName(fullName);
        currentUser.setEmail(email);
        currentUser.setPhone(phone);
        currentUser.setDeliveryAddress(deliveryAddress);

        UserSession.setCurrentUser(currentUser);

        return true;
    }

    // GET ERROR MESSAGE
    public String getErrorMessage() {
        return errorMessage;
    }
}
