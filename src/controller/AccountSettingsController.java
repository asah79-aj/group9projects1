
package controller;

import dao.UserDAO;
import model.User;
import model.UserSession;
import model.UserProfileModel;
import view.Accountsettingforuserbutton_S;
import view.Settingforuser;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class AccountSettingsController {

    private final Accountsettingforuserbutton_S view;
    private final UserProfileModel profileModel;
    private final UserDAO userDAO;

    private int currentUserId;

    public AccountSettingsController(Accountsettingforuserbutton_S view) {

        this.view = view;
        this.profileModel = new UserProfileModel();
        this.userDAO = new UserDAO();

        loadAccountDetails();

        view.getChangePhotoButton().addActionListener(
                e -> chooseProfilePhoto()
        );

        view.getSaveChangesButton().addActionListener(
                e -> saveChanges()
        );

        view.getCancelButton().addActionListener(
                e -> cancelChanges()
        );

        view.getBackButton().addActionListener(
                e -> goBack()
        );
    }

    // LOAD CUSTOMER DETAILS AND EXISTING PHOTO
    private void loadAccountDetails() {

        User user = profileModel.loadProfile();

        if (user == null) {
            JOptionPane.showMessageDialog(
                    view,
                    profileModel.getErrorMessage(),
                    "Account Settings Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        currentUserId = user.getId();

        view.setFullName(user.getFullName());
        view.setEmail(user.getEmail());
        view.setPhone(user.getPhone());
        view.setDeliveryAddress(user.getDeliveryAddress());

        view.setCustomerName(user.getFullName());

        byte[] photoData =
                userDAO.getProfilePicture(currentUserId);

        if (photoData != null && photoData.length > 0) {
            displayPhoto(photoData);
        } else {
            view.showNoProfilePhoto();
        }
    }

    // SAVE CUSTOMER DETAILS
    private void saveChanges() {

        boolean updated = profileModel.updateProfile(
                view.getFullName(),
                view.getEmail(),
                view.getPhone(),
                view.getDeliveryAddress()
        );

        if (updated) {

            JOptionPane.showMessageDialog(
                    view,
                    "Account details updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadAccountDetails();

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

        loadAccountDetails();

        JOptionPane.showMessageDialog(
                view,
                "Changes cancelled."
        );
    }

    // CHANGE PROFILE PHOTO
    private void chooseProfilePhoto() {

        if (currentUserId <= 0) {
            JOptionPane.showMessageDialog(
                    view,
                    "Please log in first!"
            );
            return;
        }

        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle("Choose Profile Picture");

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
                JOptionPane.showMessageDialog(
                        view,
                        "Please select a valid image!"
                );
                return;
            }

            byte[] imageData = convertImage(image);

            boolean saved = userDAO.saveProfilePicture(
                    currentUserId,
                    imageData
            );

            if (saved) {

                displayPhoto(imageData);

                JOptionPane.showMessageDialog(
                        view,
                        "Profile picture updated successfully!"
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
                    "Unable to read selected image: " + e.getMessage(),
                    "Image Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // CONVERT IMAGE TO JPEG BYTE ARRAY
    private byte[] convertImage(BufferedImage original)
            throws IOException {

        int maxSize = 800;

        int originalWidth = original.getWidth();
        int originalHeight = original.getHeight();

        double scale = Math.min(
                1.0,
                (double) maxSize /
                Math.max(originalWidth, originalHeight)
        );

        int width = Math.max(1, (int) (originalWidth * scale));
        int height = Math.max(1, (int) (originalHeight * scale));

        Image resized = original.getScaledInstance(
                width,
                height,
                Image.SCALE_SMOOTH
        );

        BufferedImage outputImage = new BufferedImage(
                width,
                height,
                BufferedImage.TYPE_INT_RGB
        );

        java.awt.Graphics2D graphics = outputImage.createGraphics();
        graphics.drawImage(resized, 0, 0, null);
        graphics.dispose();

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        ImageIO.write(outputImage, "jpg", output);

        return output.toByteArray();
    }

    // DISPLAY PROFILE PHOTO
    private void displayPhoto(byte[] imageData) {

        try {

            BufferedImage image = ImageIO.read(
                    new ByteArrayInputStream(imageData)
            );

            if (image == null) {
                view.showNoProfilePhoto();
                return;
            }

            int width = view.getPhotoWidth();
            int height = view.getPhotoHeight();

            Image resized = image.getScaledInstance(
                    width,
                    height,
                    Image.SCALE_SMOOTH
            );

            view.displayProfilePhoto(
                    new ImageIcon(resized)
            );

        } catch (IOException e) {

            System.out.println(
                    "Account Photo Error: " + e.getMessage()
            );
        }
    }

    // BACK TO SETTINGS PAGE
    private void goBack() {

        new Settingforuser().setVisible(true);
        view.dispose();
    }
}
