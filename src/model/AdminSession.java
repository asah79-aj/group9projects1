
package model;

public class AdminSession {

    private static dao.AdminProfileDAO.AdminProfile currentAdmin;

    public static void setCurrentAdmin(
            dao.AdminProfileDAO.AdminProfile admin) {
        currentAdmin = admin;
    }

    public static dao.AdminProfileDAO.AdminProfile getCurrentAdmin() {
        return currentAdmin;
    }

    public static boolean isLoggedIn() {
        return currentAdmin != null;
    }

    public static void clearSession() {
        currentAdmin = null;
    }
}
