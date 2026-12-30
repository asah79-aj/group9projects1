
package dao;

import database.DataConnection;
import model.AdminProfileModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminProfileDAO {

    // LOAD ADMIN PROFILE
    public AdminProfileModel getAdminProfile(String email) {

        String sql = "SELECT * FROM admin_profile WHERE admin_email = ?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, email);

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {
                    AdminProfileModel admin = new AdminProfileModel();

                    admin.setAdminId(rs.getInt("admin_id"));
                    admin.setAdminEmail(rs.getString("admin_email"));
                    admin.setFullName(rs.getString("full_name"));
                    admin.setPhone(rs.getString("phone"));
                    admin.setProfilePicturePath(
                            rs.getString("profile_picture_path"));

                    return admin;
                }
            }

        } catch (Exception e) {
            System.out.println("Error loading admin profile: "
                    + e.getMessage());
        }

        return null;
    }

    // UPDATE ADMIN PROFILE
    public boolean updateAdminProfile(AdminProfileModel admin) {

        String sql = "UPDATE admin_profile SET full_name = ?, "
                + "phone = ?, profile_picture_path = ? "
                + "WHERE admin_id = ?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, admin.getFullName());
            pst.setString(2, admin.getPhone());
            pst.setString(3, admin.getProfilePicturePath());
            pst.setInt(4, admin.getAdminId());

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error updating admin profile: "
                    + e.getMessage());
        }

        return false;
    }
}
