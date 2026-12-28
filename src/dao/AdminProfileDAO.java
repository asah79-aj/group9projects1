
package dao;

import database.DataConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminProfileDAO {

    private String errorMessage;

    public String getErrorMessage() {
        return errorMessage;
    }

    // ADMIN PROFILE DATA
    public static class AdminProfile {

        private final int id;
        private final String fullName;
        private final String email;
        private final String phone;

        public AdminProfile(int id, String fullName,
                            String email, String phone) {
            this.id = id;
            this.fullName = fullName;
            this.email = email;
            this.phone = phone;
        }

        public int getId() {
            return id;
        }

        public String getFullName() {
            return fullName;
        }

        public String getEmail() {
            return email;
        }

        public String getPhone() {
            return phone;
        }
    }

    // LOAD ADMIN PROFILE
    public AdminProfile getAdminById(int adminId) {

        String sql = "SELECT id, full_name, email, phone "
                   + "FROM users WHERE id = ?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, adminId);

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {
                    return new AdminProfile(
                        rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("phone")
                    );
                }
            }

        } catch (SQLException e) {
            errorMessage = e.getMessage();
            e.printStackTrace();
        }

        return null;
    }

    // UPDATE ADMIN DETAILS
    public boolean updateAdmin(int adminId, String name,
                               String email, String phone) {

        String sql = "UPDATE users SET full_name=?, email=?, phone=? "
                   + "WHERE id=?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setString(2, email);
            pst.setString(3, phone);
            pst.setInt(4, adminId);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            errorMessage = e.getMessage();
            e.printStackTrace();
            return false;
        }
    }

    // SAVE PROFILE PHOTO
    public boolean saveProfilePicture(int adminId, byte[] image) {

        String sql = "UPDATE users SET profile_picture=? WHERE id=?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setBytes(1, image);
            pst.setInt(2, adminId);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            errorMessage = e.getMessage();
            e.printStackTrace();
            return false;
        }
    }

    // GET PROFILE PHOTO
    public byte[] getProfilePicture(int adminId) {

        String sql = "SELECT profile_picture FROM users WHERE id=?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, adminId);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return rs.getBytes("profile_picture");
                }
            }

        } catch (SQLException e) {
            errorMessage = e.getMessage();
            e.printStackTrace();
        }

        return null;
    }

    // REMOVE PROFILE PHOTO
    public boolean removeProfilePicture(int adminId) {

        String sql = "UPDATE users SET profile_picture=NULL WHERE id=?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, adminId);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            errorMessage = e.getMessage();
            e.printStackTrace();
            return false;
        }
    }
    
    public AdminProfile getAdminByEmail(String email) {

    String sql = "SELECT id, full_name, email, phone FROM users WHERE email = ?";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setString(1, email);

        try (ResultSet rs = pst.executeQuery()) {

            if (rs.next()) {
                return new AdminProfile(
                    rs.getInt("id"),
                    rs.getString("full_name"),
                    rs.getString("email"),
                    rs.getString("phone")
                );
            }
        }

    } catch (SQLException e) {
        errorMessage = e.getMessage();
        e.printStackTrace();
    }

    return null;
}
}
