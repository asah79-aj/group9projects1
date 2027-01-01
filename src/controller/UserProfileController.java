package controller;

import dao.UserDAO;
import model.User;
import model.UserSession;
import view.UserprofileFrame;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.prefs.Preferences;
import javax.imageio.ImageIO;

public class UserProfileController {

    private final UserprofileFrame view;
    private final UserDAO userDAO;

    private int currentUserId;

    private final Preferences preferences =
            Preferences.userNodeForPackage(UserProfileController.class)
                    .node("profile_photos");

    public UserProfileController(UserprofileFrame view) {

        this.view = view;
        this.userDAO = new UserDAO();

        loadUserProfile();

        view.getChangePhotoButton().addActionListener(
                e -> chooseProfilePhoto()
        );

        view.getRemovePhotoButton().addActionListener(
                e -> removeProfilePhoto()
        );

        view.getSaveChangesButton().addActionListener(
                e -> saveProfile()
        );

        view.getCancelButton().addActionListener(
                e -> cancelChanges()
        );
    }

    public void loadUserProfile() {

        User currentUser = UserSession.getCurrentUser();

        if (currentUser == null) {

            showError(
                    "No user is currently logged in!",
                    "Profile Error"
            );

            return;
        }

        User user = userDAO.getUserProfile(currentUser.getId());

        if (user == null) {

            showError(
                    "Unable to load profile information!",
                    "Profile Error"
            );

            return;
        }

        UserSession.setCurrentUser(user);

        currentUserId = user.getId();

        view.displayUserDetails(user);

        byte[] photoData =
                userDAO.getProfilePicture(currentUserId);

        if (photoData != null && photoData.length > 0) {

            displayPhoto(photoData);

        } else {

            preferences.remove("user_" + currentUserId);

            restoreDefaultPhoto();
        }
    }

    private void saveProfile() {

        User currentUser = UserSession.getCurrentUser();

        if (currentUser == null) {

            showError(
                    "Please log in first!",
                    "Update Failed"
            );

            return;
        }

        String fullName = view.getFullName().trim();
        String email = view.getEmail().trim().toLowerCase();
        String phone = view.getPhone().trim();
        String deliveryAddress =
                view.getDeliveryAddress().trim();

        String validationError = validateProfile(
                fullName,
                email,
                phone,
                deliveryAddress
        );

        if (validationError != null) {

            showError(validationError, "Update Failed");
            return;
        }

        boolean updated = userDAO.updateUserProfile(
                currentUser.getId(),
                fullName,
                email,
                phone,
                deliveryAddress
        );

        if (!updated) {

            showError(
                    "Profile update failed. Email may already be in use "
                    + "or a database error occurred!",
                    "Update Failed"
            );

            return;
        }

        currentUser.setFullName(fullName);
        currentUser.setEmail(email);
        currentUser.setPhone(phone);
        currentUser.setDeliveryAddress(deliveryAddress);

        UserSession.setCurrentUser(currentUser);

        JOptionPane.showMessageDialog(
                view,
                "Profile and delivery address updated successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );

        loadUserProfile();
    }

    private String validateProfile(
            String fullName,
            String email,
            String phone,
            String deliveryAddress) {

        if (fullName.isEmpty()
                || email.isEmpty()
                || phone.isEmpty()
                || deliveryAddress.isEmpty()) {

            return "Please fill in all profile fields!";
        }

        if (!fullName.matches("[a-zA-Z ]+")) {

            return "Name must contain only letters and spaces!";
        }

        if (!email.matches(
                "^[A-Za-z0-9._%+-]+@gmail\\.com$")) {

            return "Please enter a valid Gmail address!";
        }

        String digits = phone.replaceAll("[^0-9]", "");

        if (digits.startsWith("977") && digits.length() == 13) {
            digits = digits.substring(3);
        }

        if (!digits.matches("[0-9]{10}")) {

            return "Please enter a valid 10-digit phone number!";
        }

        return null;
    }

    private void cancelChanges() {

        loadUserProfile();

        JOptionPane.showMessageDialog(
                view,
                "Changes cancelled."
        );
    }

    private void chooseProfilePhoto() {

        if (currentUserId <= 0) {

            showError(
                    "Please log in first!",
                    "Profile Error"
            );

            return;
        }

        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle(
                "Choose Your Profile Picture"
        );

        chooser.setFileFilter(
                new FileNameExtensionFilter(
                        "Image Files (JPG, JPEG, PNG)",
                        "jpg", "jpeg", "png"
                )
        );

        int result = chooser.showOpenDialog(view);

        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File selectedFile = chooser.getSelectedFile();

        try {

            BufferedImage image = ImageIO.read(selectedFile);

            if (image == null) {

                showError(
                        "Please select a valid image!",
                        "Invalid Image"
                );

                return;
            }

            byte[] imageData = toBytes(image);

            boolean saved = userDAO.saveProfilePicture(
                    currentUserId,
                    imageData
            );

            if (saved) {

                displayPhoto(imageData);

                preferences.remove(
                        "user_" + currentUserId
                );

                JOptionPane.showMessageDialog(
                        view,
                        "Profile picture saved successfully!"
                );

            } else {

                showError(
                        "Unable to save profile picture!",
                        "Database Error"
                );
            }

        } catch (IOException e) {

            showError(
                    "Unable to read selected image!",
                    "Image Error"
            );
        }
    }

    private void removeProfilePhoto() {

        if (currentUserId <= 0) {

            showError(
                    "Please log in first!",
                    "Profile Error"
            );

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                view,
                "Are you sure you want to remove your profile picture?",
                "Remove Profile Picture",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        boolean removed =
                userDAO.removeProfilePicture(currentUserId);

        if (removed) {

            preferences.remove(
                    "user_" + currentUserId
            );

            restoreDefaultPhoto();

            JOptionPane.showMessageDialog(
                    view,
                    "Profile picture removed successfully!"
            );

        } else {

            showError(
                    "Unable to remove profile picture!",
                    "Database Error"
            );
        }
    }

    private void restoreDefaultPhoto() {

        view.displayProfilePhoto(
                view.getDefaultProfilePhoto()
        );
    }

    private byte[] toBytes(BufferedImage image)
            throws IOException {

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        ImageIO.write(image, "png", output);

        return output.toByteArray();
    }

    private void displayPhoto(byte[] imageData) {

        try {

            BufferedImage image = ImageIO.read(
                    new ByteArrayInputStream(imageData)
            );

            if (image == null) {
                return;
            }

            int width = view.getProfilePhotoWidth();
            int height = view.getProfilePhotoHeight();

            if (width <= 0) {
                width = 120;
            }

            if (height <= 0) {
                height = 120;
            }

            Image resizedImage = image.getScaledInstance(
                    width,
                    height,
                    Image.SCALE_SMOOTH
            );

            view.displayProfilePhoto(
                    new ImageIcon(resizedImage)
            );

        } catch (IOException e) {

            System.out.println(
                    "Display Photo Error: " + e.getMessage()
            );
        }
    }

    private void showError(String message, String title) {

        JOptionPane.showMessageDialog(
                view,
                message,
                title,
                JOptionPane.ERROR_MESSAGE
        );
    }
}