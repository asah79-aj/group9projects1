package controller;

import dao.AdminProfileDAO;
import model.AdminProfileModel;
import view.ADMINPROFILE;

import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

public class AdminProfileController {

    private static final String ADMIN_EMAIL =
            "onlineshoppingnexcart@gmail.com";

    private final AdminProfileDAO adminDAO;
    private final ADMINPROFILE view;

    private AdminProfileModel admin;
    private String originalName;
    private String originalPhone;
    private String originalPhotoPath;
    private String currentPhotoPath;

    public AdminProfileController(ADMINPROFILE view) {
        this.view = view;
        this.adminDAO = new AdminProfileDAO();

        view.getChangePhotoButton().addActionListener(e -> changeProfilePhoto());
        view.getRemovePhotoButton().addActionListener(e -> removeProfilePhoto());
        view.getSaveChangesButton().addActionListener(e -> saveChanges());
        view.getCancelButton().addActionListener(e -> cancelChanges());

        loadAdminProfile();
    }

    private void loadAdminProfile() {
        admin = adminDAO.getAdminProfile(ADMIN_EMAIL);

        if (admin == null) {
            JOptionPane.showMessageDialog(
                    view,
                    "Unable to load admin profile."
            );
            return;
        }

        originalName = admin.getFullName();
        originalPhone = admin.getPhone();
        originalPhotoPath = admin.getProfilePicturePath();
        currentPhotoPath = originalPhotoPath;

        view.setAdminProfileDetails(
                admin.getFullName(),
                admin.getAdminEmail(),
                admin.getPhone()
        );

        view.displayProfilePhotoPath(currentPhotoPath);
    }

    private void saveChanges() {
        if (admin == null) {
            JOptionPane.showMessageDialog(
                    view,
                    "Admin profile is not available."
            );
            return;
        }

        String fullName = view.getFullName();
        String phone = view.getPhone();

        if (fullName.isEmpty()) {
            JOptionPane.showMessageDialog(
                    view,
                    "Please enter your full name."
            );
            return;
        }

        AdminProfileModel updatedAdmin = new AdminProfileModel();

        updatedAdmin.setAdminId(admin.getAdminId());
        updatedAdmin.setAdminEmail(admin.getAdminEmail());
        updatedAdmin.setFullName(fullName);
        updatedAdmin.setPhone(phone);
        updatedAdmin.setProfilePicturePath(currentPhotoPath);

        boolean updated = adminDAO.updateAdminProfile(updatedAdmin);

        if (updated) {
            admin = updatedAdmin;

            originalName = fullName;
            originalPhone = phone;
            originalPhotoPath = currentPhotoPath;

            view.setAdminProfileDetails(
                    fullName,
                    admin.getAdminEmail(),
                    phone
            );

            JOptionPane.showMessageDialog(
                    view,
                    "Admin profile updated successfully!"
            );
        } else {
            JOptionPane.showMessageDialog(
                    view,
                    "Failed to update admin profile."
            );
        }
    }

    private void cancelChanges() {
        if (admin == null) {
            return;
        }

        admin.setFullName(originalName);
        admin.setPhone(originalPhone);
        admin.setProfilePicturePath(originalPhotoPath);

        currentPhotoPath = originalPhotoPath;

        view.setAdminProfileDetails(
                originalName,
                admin.getAdminEmail(),
                originalPhone
        );

        view.displayProfilePhotoPath(originalPhotoPath);
    }

    private void changeProfilePhoto() {
        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle("Select Admin Profile Photo");

        FileNameExtensionFilter filter =
                new FileNameExtensionFilter(
                        "Image Files (JPG, PNG, JPEG)",
                        "jpg",
                        "jpeg",
                        "png"
                );

        chooser.setFileFilter(filter);

        int result = chooser.showOpenDialog(view);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            currentPhotoPath = selectedFile.getAbsolutePath();

            view.displayProfilePhotoPath(currentPhotoPath);
        }
    }

    private void removeProfilePhoto() {
        currentPhotoPath = null;
        view.displayProfilePhotoPath(null);

        JOptionPane.showMessageDialog(
                view,
                "Profile photo removed. Click Save Changes to confirm."
        );
    }
}