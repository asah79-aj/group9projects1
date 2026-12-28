
package controller;

import model.User;
import model.UserProfileModel;
import view.UserprofileFrame;
import dao.UserDAO;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.Image;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.prefs.Preferences;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class UserProfileController {

    private final UserprofileFrame view;
    private final UserProfileModel profileModel;
    private final UserDAO userDAO;

    private int currentUserId;

    private final Preferences preferences =
            Preferences.userNodeForPackage(UserProfileController.class)
                    .node("profile_photos");

    // CONSTRUCTOR
    public UserProfileController(UserprofileFrame view) {

        this.view = view;
        this.profileModel = new UserProfileModel();
        this.userDAO = new UserDAO();

        // LOAD USER PROFILE
        loadUserProfile();

        // CHANGE PROFILE PHOTO
        view.getChangePhotoButton().addActionListener(
                e -> chooseProfilePhoto()
        );

        // REMOVE PROFILE PHOTO
        view.getRemovePhotoButton().addActionListener(
                e -> removeProfilePhoto()
        );

        // SAVE PROFILE DETAILS
        view.getSaveChangesButton().addActionListener(
                e -> saveProfile()
        );

        // CANCEL CHANGES
        view.getCancelButton().addActionListener(
                e -> cancelChanges()
        );
    }

    // LOAD USER DETAILS AND PHOTO
    public void loadUserProfile() {

        User user = profileModel.loadProfile();

        if (user == null) {

            JOptionPane.showMessageDialog(
                    view,
                    profileModel.getErrorMessage(),
                    "Profile Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        currentUserId = user.getId();

        view.displayUserDetails(user);

        // LOAD PHOTO FROM MYSQL
        byte[] photoData =
                userDAO.getProfilePicture(currentUserId);

        if (photoData != null && photoData.length > 0) {

            displayPhoto(photoData);

        } else {

            preferences.remove("user_" + currentUserId);

            restoreDefaultPhoto();
        }
    }

    // SAVE PROFILE DETAILS
    private void saveProfile() {

        boolean updated = profileModel.updateProfile(
                view.getFullName(),
                view.getEmail(),
                view.getPhone(),
                view.getDeliveryAddress()
        );

        if (updated) {

            JOptionPane.showMessageDialog(
                    view,
                    "Profile and delivery address updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            // RELOAD UPDATED DATA
            loadUserProfile();

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    profileModel.getErrorMessage(),
                    "Update Failed",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    // CANCEL CHANGES
    private void cancelChanges() {

        loadUserProfile();

        JOptionPane.showMessageDialog(
                view,
                "Changes cancelled."
        );
    }

    // SELECT PROFILE PHOTO
    private void chooseProfilePhoto() {

        if (currentUserId <= 0) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please log in first!"
            );

            return;
        }

        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle(
                "Choose Your Profile Picture"
        );

        FileNameExtensionFilter filter =
                new FileNameExtensionFilter(
                        "Image Files (JPG, JPEG, PNG)",
                        "jpg", "jpeg", "png"
                );

        chooser.setFileFilter(filter);

        int result = chooser.showOpenDialog(view);

        if (result == JFileChooser.APPROVE_OPTION) {

            File selectedFile = chooser.getSelectedFile();

            try {

                BufferedImage image =
                        ImageIO.read(selectedFile);

                if (image == null) {

                    JOptionPane.showMessageDialog(
                            view,
                            "Please select a valid image!",
                            "Invalid Image",
                            JOptionPane.ERROR_MESSAGE
                    );

                    return;
                }

                byte[] imageData = toBytes(image);

                // SAVE PHOTO IN MYSQL
                boolean saved =
                        userDAO.saveProfilePicture(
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

                    JOptionPane.showMessageDialog(
                            view,
                            "Unable to save profile picture!",
                            "Database Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }

            } catch (IOException e) {

                JOptionPane.showMessageDialog(
                        view,
                        "Unable to read selected image!",
                        "Image Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    // REMOVE PROFILE PHOTO
    private void removeProfilePhoto() {

        if (currentUserId <= 0) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please log in first!"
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

            // SHOW DEFAULT AVATAR
            restoreDefaultPhoto();

            JOptionPane.showMessageDialog(
                    view,
                    "Profile picture removed successfully!"
            );

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    "Unable to remove profile picture!",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // RESTORE DEFAULT PROFILE PHOTO
    private void restoreDefaultPhoto() {

        view.displayProfilePhoto(
                view.getDefaultProfilePhoto()
        );
    }

    // CONVERT IMAGE TO BYTE ARRAY
    private byte[] toBytes(BufferedImage image)
            throws IOException {

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        ImageIO.write(image, "png", output);

        return output.toByteArray();
    }

    // DISPLAY PROFILE PHOTO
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
}
