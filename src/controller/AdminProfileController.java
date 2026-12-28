
package controller;

import dao.AdminProfileDAO;
import model.AdminProfileModel;
import model.AdminSession;
import view.ADMINPROFILE;

import javax.swing.*;
import javax.imageio.ImageIO;
import java.awt.Image;
import java.io.File;
import java.io.ByteArrayInputStream;
import java.nio.file.Files;

public class AdminProfileController {

    private final ADMINPROFILE view;
    private final AdminProfileModel model;

    private int adminId;
    private Icon defaultPhoto;

    public AdminProfileController(ADMINPROFILE view) {

        this.view = view;
        this.model = new AdminProfileModel();

        if (!AdminSession.isLoggedIn()) {
            JOptionPane.showMessageDialog(view,
                    "Admin session not found. Please login again.");
            view.dispose();
            return;
        }

        AdminProfileDAO.AdminProfile admin =
                AdminSession.getCurrentAdmin();

        adminId = admin.getId();

        loadProfile();

        view.getSaveChangesButton().addActionListener(e -> saveChanges());
        view.getChangePhotoButton().addActionListener(e -> changePhoto());
        view.getRemovePhotoButton().addActionListener(e -> removePhoto());

        // Close only the profile window.
        view.getCancelButton().addActionListener(e -> closeProfile());
    }

    private void closeProfile() {
        view.dispose();
    }

    private void loadProfile() {

        AdminProfileDAO.AdminProfile admin = model.loadProfile(adminId);

        if (admin == null) {
            JOptionPane.showMessageDialog(view, model.getErrorMessage());
            return;
        }

        view.setAdminProfileDetails(
                admin.getFullName(),
                admin.getEmail(),
                admin.getPhone()
        );

        defaultPhoto = view.getDefaultProfilePhoto();

        byte[] photo = model.getProfilePhoto(adminId);

        if (photo != null && photo.length > 0) {
            displayPhoto(photo);
        }
    }

    private void saveChanges() {

        String name = view.getFullName();
        String email = view.getEmail();
        String phone = view.getPhone();

        if (model.updateProfile(adminId, name, email, phone)) {

            JOptionPane.showMessageDialog(view,
                    "Admin profile updated successfully!");

            AdminProfileDAO.AdminProfile updated =
                    new AdminProfileDAO().getAdminByEmail(email);

            if (updated != null) {
                AdminSession.setCurrentAdmin(updated);
            }

        } else {
            JOptionPane.showMessageDialog(view,
                    model.getErrorMessage(),
                    "Update Failed",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void changePhoto() {

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select Admin Profile Photo");

        int result = chooser.showOpenDialog(view);

        if (result == JFileChooser.APPROVE_OPTION) {

            File file = chooser.getSelectedFile();

            try {
                byte[] image = Files.readAllBytes(file.toPath());

                if (image.length == 0 || image.length > 5 * 1024 * 1024) {
                    JOptionPane.showMessageDialog(view,
                            "Please select an image smaller than 5 MB.");
                    return;
                }

                Image decodedImage =
                        ImageIO.read(new ByteArrayInputStream(image));

                if (decodedImage == null) {
                    JOptionPane.showMessageDialog(view,
                            "Please select a valid image file.");
                    return;
                }

                if (model.saveProfilePhoto(adminId, image)) {
                    displayPhoto(image);
                    JOptionPane.showMessageDialog(view,
                            "Profile photo updated successfully!");
                } else {
                    JOptionPane.showMessageDialog(view,
                            "Could not save profile photo. "
                            + model.getErrorMessage());
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view,
                        "Invalid image file: " + ex.getMessage());
            }
        }
    }

    private void removePhoto() {

        int choice = JOptionPane.showConfirmDialog(
                view,
                "Are you sure you want to remove your profile photo?",
                "Remove Profile Photo",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            if (model.removeProfilePhoto(adminId)) {
                view.displayProfilePhoto(defaultPhoto);

                JOptionPane.showMessageDialog(view,
                        "Profile photo removed successfully!");
            } else {
                JOptionPane.showMessageDialog(view,
                        "Could not remove profile photo. "
                        + model.getErrorMessage());
            }
        }
    }

    private void displayPhoto(byte[] imageBytes) {

        try {
            Image image = ImageIO.read(
                    new ByteArrayInputStream(imageBytes));

            if (image == null) {
                JOptionPane.showMessageDialog(view,
                        "The saved profile photo is invalid.");
                return;
            }

            int width = view.getProfilePhotoWidth();
            int height = view.getProfilePhotoHeight();

            if (width <= 0) width = 120;
            if (height <= 0) height = 120;

            Image scaled = image.getScaledInstance(
                    width, height, Image.SCALE_SMOOTH);

            view.displayProfilePhoto(new ImageIcon(scaled));

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
