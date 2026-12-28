
package model;

import dao.AdminDashboardDAO;

public class AdminDashboardModel {

    private final AdminDashboardDAO dao = new AdminDashboardDAO();

    public int getTotalUsers() {
        return dao.getTotalUsers();
    }
}
