
package controller;

import dao.AdminProfileDAO;
import model.AdminProfileModel;
import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

public class AdminProfileController {

    private final AdminProfileDAO adminDAO;
    private AdminProfileModel admin;

    private static final String ADMIN_EMAIL =
            "onlineshoppingnexcart@gmail.com";

    private String originalName;
    private String originalPhone;
    private String originalPhotoPath;

    public AdminProfileController() {
        adminDAO = new AdminProfileDAO();
    }

    // LOAD ADMIN PROFILE
    public AdminProfileModel loadAdminProfile() {

        admin = adminDAO.getAdminProfile(ADMIN_EMAIL);

        if (admin != null) {
            originalName = admin.getFullName();
            originalPhone = admin.getPhone();
            originalPhotoPath = admin.getProfilePicturePath();
        }

        return admin;
    }

    // SAVE ADMIN PROFILE
    public boolean updateAdminProfile(
            String fullName,
            String phone,
            String profilePicturePath) {

        if (admin == null) {
            return false;
        }

        if (fullName == null || fullName.trim().isEmpty()) {
            return false;
        }

        AdminProfileModel updatedAdmin = new AdminProfileModel();

        updatedAdmin.setAdminId(admin.getAdminId());
        updatedAdmin.setAdminEmail(admin.getAdminEmail());
        updatedAdmin.setFullName(fullName.trim());
        updatedAdmin.setPhone(phone == null ? "" : phone.trim());
        updatedAdmin.setProfilePicturePath(profilePicturePath);

        boolean success = adminDAO.updateAdminProfile(updatedAdmin);

        if (success) {
            admin = updatedAdmin;

            originalName = admin.getFullName();
            originalPhone = admin.getPhone();
            originalPhotoPath = admin.getProfilePicturePath();
        }

        return success;
    }

    // CANCEL CHANGES
    public AdminProfileModel cancelChanges() {

        if (admin == null) {
            return null;
        }

        admin.setFullName(originalName);
        admin.setPhone(originalPhone);
        admin.setProfilePicturePath(originalPhotoPath);

        return admin;
    }

    // GET CURRENT ADMIN
    public AdminProfileModel getAdmin() {
        return admin;
    }

    // GET ORIGINAL PHOTO PATH
    public String getOriginalPhotoPath() {
        return originalPhotoPath;
    }
    
   
// SELECT ADMIN PROFILE PHOTO
public String selectProfilePhoto() {

    JFileChooser chooser = new JFileChooser();

    chooser.setDialogTitle("Select Admin Profile Photo");

    FileNameExtensionFilter filter =
            new FileNameExtensionFilter(
                    "Image Files (JPG, PNG, JPEG)",
                    "jpg", "jpeg", "png"
            );

    chooser.setFileFilter(filter);

    int result = chooser.showOpenDialog(null);

    if (result == JFileChooser.APPROVE_OPTION) {

        File selectedFile = chooser.getSelectedFile();

        return selectedFile.getAbsolutePath();
    }

    return null;
}

}
