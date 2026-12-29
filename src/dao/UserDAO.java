
package dao;

import database.DataConnection;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    // FIND USER ID
    private int getUserId(Connection con, String email, String phone)
            throws SQLException {

        String sql;

        if (email != null && !email.trim().isEmpty()) {
            sql = "SELECT id FROM users WHERE email = ?";
        } else if (phone != null && !phone.trim().isEmpty()) {
            sql = "SELECT id FROM users WHERE phone = ?";
        } else {
            return -1;
        }

        try (PreparedStatement pst = con.prepareStatement(sql)) {

            if (email != null && !email.trim().isEmpty()) {
                pst.setString(1, email.trim());
            } else {
                pst.setString(1, phone.trim());
            }

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }

        return -1;
    }

    // REGISTER USER
    public boolean registerUser(User user) {

        String sql = "INSERT INTO users "
                + "(full_name, email, phone, password) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DataConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, user.getFullName());
                pst.setString(2, user.getEmail());
                pst.setString(3, user.getPhone());
                pst.setString(4, user.getPassword());

                return pst.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Register Error: " + e.getMessage());
            return false;
        }
    }

    // LOGIN USER
    public User loginUser(String email, String password) {

        String sql = "SELECT * FROM users "
                + "WHERE email = ? AND password = ?";

        try (Connection con = DataConnection.getConnection()) {

            if (con == null) {
                return null;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, email);
                pst.setString(2, password);

                try (ResultSet rs = pst.executeQuery()) {

                    if (rs.next()) {

                        User user = new User();

                        user.setId(rs.getInt("id"));
                        user.setFullName(rs.getString("full_name"));
                        user.setEmail(rs.getString("email"));
                        user.setPhone(rs.getString("phone"));
                        user.setPassword(rs.getString("password"));

                        return user;
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Login Error: " + e.getMessage());
        }

        return null;
    }

    // CHECK EMAIL
    public boolean emailExists(String email) {

        String sql = "SELECT email FROM users WHERE email = ?";

        try (Connection con = DataConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, email);

                try (ResultSet rs = pst.executeQuery()) {
                    return rs.next();
                }
            }

        } catch (SQLException e) {
            System.out.println("Email Check Error: " + e.getMessage());
            return false;
        }
    }

    // CHECK PHONE
    public boolean phoneExists(String phone) {

        String sql = "SELECT phone FROM users WHERE phone = ?";

        try (Connection con = DataConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, phone);

                try (ResultSet rs = pst.executeQuery()) {
                    return rs.next();
                }
            }

        } catch (SQLException e) {
            System.out.println("Phone Check Error: " + e.getMessage());
            return false;
        }
    }

    // CHECK CURRENT AND PREVIOUS PASSWORDS
    public boolean isPasswordPreviouslyUsed(
            String email,
            String phone,
            String newPassword) {

        String currentSql =
                "SELECT password FROM users WHERE id = ?";

        String historySql =
                "SELECT old_password FROM password_history "
                + "WHERE user_id = ? AND old_password = ?";

        try (Connection con = DataConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            int userId = getUserId(con, email, phone);

            if (userId == -1) {
                return false;
            }

            // CHECK CURRENT PASSWORD
            try (PreparedStatement pst =
                    con.prepareStatement(currentSql)) {

                pst.setInt(1, userId);

                try (ResultSet rs = pst.executeQuery()) {
                    if (rs.next()
                            && newPassword.equals(rs.getString("password"))) {
                        return true;
                    }
                }
            }

            // CHECK PREVIOUS PASSWORDS
            try (PreparedStatement pst =
                    con.prepareStatement(historySql)) {

                pst.setInt(1, userId);
                pst.setString(2, newPassword);

                try (ResultSet rs = pst.executeQuery()) {
                    return rs.next();
                }
            }

        } catch (SQLException e) {
            System.out.println(
                    "Password History Error: " + e.getMessage());
        }

        return false;
    }

    // UPDATE PASSWORD
    public boolean updatePassword(
            String email,
            String phone,
            String newPassword) {

        String historySql =
                "INSERT INTO password_history "
                + "(user_id, old_password) VALUES (?, ?)";

        String updateSql =
                "UPDATE users SET password = ? WHERE id = ?";

        Connection con = null;

        try {
            con = DataConnection.getConnection();

            if (con == null) {
                return false;
            }

            con.setAutoCommit(false);

            int userId = getUserId(con, email, phone);

            if (userId == -1) {
                con.rollback();
                System.out.println("Password Update: User not found.");
                return false;
            }

            String oldPassword = null;

            String selectSql =
                    "SELECT password FROM users WHERE id = ?";

            try (PreparedStatement pst =
                    con.prepareStatement(selectSql)) {

                pst.setInt(1, userId);

                try (ResultSet rs = pst.executeQuery()) {
                    if (rs.next()) {
                        oldPassword = rs.getString("password");
                    }
                }
            }

            if (oldPassword == null) {
                con.rollback();
                return false;
            }

            // SAVE OLD PASSWORD
            try (PreparedStatement pst =
                    con.prepareStatement(historySql)) {

                pst.setInt(1, userId);
                pst.setString(2, oldPassword);
                pst.executeUpdate();
            }

            // UPDATE NEW PASSWORD
            try (PreparedStatement pst =
                    con.prepareStatement(updateSql)) {

                pst.setString(1, newPassword);
                pst.setInt(2, userId);

                int rows = pst.executeUpdate();

                if (rows > 0) {
                    con.commit();
                    System.out.println(
                            "Password updated successfully!");
                    return true;
                } else {
                    con.rollback();
                    return false;
                }
            }

        } catch (SQLException e) {

            System.out.println(
                    "Update Password Error: " + e.getMessage());

            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException rollbackError) {
                    System.out.println(
                            "Rollback Error: "
                            + rollbackError.getMessage());
                }
            }

            return false;

        } finally {

            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException e) {
                    System.out.println(
                            "Database Close Error: " + e.getMessage());
                }
            }
        }
    }

    // LOAD USER PROFILE
    public User getUserProfile(int userId) {

        String sql = "SELECT id, full_name, email, phone, "
                + "delivery_address FROM users WHERE id = ?";

        try (Connection con = DataConnection.getConnection()) {

            if (con == null) {
                return null;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setInt(1, userId);

                try (ResultSet rs = pst.executeQuery()) {

                    if (rs.next()) {

                        User user = new User();

                        user.setId(rs.getInt("id"));
                        user.setFullName(rs.getString("full_name"));
                        user.setEmail(rs.getString("email"));
                        user.setPhone(rs.getString("phone"));
                        user.setDeliveryAddress(
                                rs.getString("delivery_address"));

                        return user;
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Load Profile Error: " + e.getMessage());
        }

        return null;
    }

    // UPDATE USER PROFILE
    public boolean updateUserProfile(
            int userId,
            String fullName,
            String email,
            String phone,
            String deliveryAddress) {

        String sql = "UPDATE users SET full_name = ?, "
                + "email = ?, phone = ?, delivery_address = ? "
                + "WHERE id = ?";

        try (Connection con = DataConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, fullName);
                pst.setString(2, email);
                pst.setString(3, phone);
                pst.setString(4, deliveryAddress);
                pst.setInt(5, userId);

                return pst.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Update Profile Error: " + e.getMessage());
            return false;
        }
    }

    // SAVE PROFILE PHOTO IN DATABASE
    public boolean saveProfilePicture(int userId, byte[] imageData) {

        String sql = "UPDATE users SET profile_picture = ? WHERE id = ?";

        try (Connection con = DataConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setBytes(1, imageData);
                pst.setInt(2, userId);

                return pst.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Save Profile Picture Error: " + e.getMessage());
            return false;
        }
    }

    // LOAD PROFILE PHOTO FROM DATABASE
    public byte[] getProfilePicture(int userId) {

        String sql = "SELECT profile_picture FROM users WHERE id = ?";

        try (Connection con = DataConnection.getConnection()) {

            if (con == null) {
                return null;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setInt(1, userId);

                try (ResultSet rs = pst.executeQuery()) {

                    if (rs.next()) {
                        return rs.getBytes("profile_picture");
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Load Profile Picture Error: " + e.getMessage());
        }

        return null;
    }
// REMOVE PROFILE PHOTO FROM DATABASE
public boolean removeProfilePicture(int userId) {

    String sql = "UPDATE users SET profile_picture = NULL WHERE id = ?";

    try (Connection con = DataConnection.getConnection()) {

        if (con == null) {
            return false;
        }

        try (PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, userId);

            return pst.executeUpdate() > 0;
        }

    } catch (SQLException e) {
        System.out.println("Remove Profile Picture Error: " + e.getMessage());
        return false;
    }
}
// VERIFY CURRENT PASSWORD FOR LOGGED-IN USER
public boolean verifyCurrentPassword(int userId, String currentPassword) {

    String sql = "SELECT id FROM users WHERE id = ? AND password = ?";

    try (Connection con = DataConnection.getConnection()) {

        if (con == null) {
            return false;
        }

        try (PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, userId);
            pst.setString(2, currentPassword);

            try (ResultSet rs = pst.executeQuery()) {
                return rs.next();
            }
        }

    } catch (SQLException e) {
        System.out.println("Verify Password Error: " + e.getMessage());
        return false;
    }
}

    // GET TOTAL REGISTERED USERS
    public int getTotalUsers() {

        String sql = "SELECT COUNT(*) AS total FROM users";

        try (Connection con = DataConnection.getConnection()) {

            if (con == null) {
                return 0;
            }

            try (PreparedStatement pst = con.prepareStatement(sql);
                 ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("total");
                }
            }

        } catch (SQLException e) {
            System.out.println(
                    "Get Total Users Error: " + e.getMessage());
        }

        return 0;
    }

}
