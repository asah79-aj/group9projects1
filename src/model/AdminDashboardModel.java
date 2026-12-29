
package model;

import dao.UserDAO;

public class AdminDashboardModel {

    private final UserDAO userDAO;

    public AdminDashboardModel() {
        this.userDAO = new UserDAO();
    }

    public int getTotalUsers() {
        return userDAO.getTotalUsers();
    }
}
