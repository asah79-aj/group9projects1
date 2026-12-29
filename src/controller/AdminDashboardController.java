
package controller;

import model.AdminDashboardModel;
import view.Dashboardforadmin;

public class AdminDashboardController {

    private final Dashboardforadmin view;
    private final AdminDashboardModel model;

    public AdminDashboardController(Dashboardforadmin view) {

        this.view = view;
        this.model = new AdminDashboardModel();

        // Dashboard button
        view.getDashboardButton().addActionListener(e -> {
            view.setVisible(true);
            view.toFront();
        });

        // Load dashboard information
        loadDashboardData();
    }

    // Load total registered customers
    private void loadDashboardData() {

        int totalUsers = model.getTotalUsers();

        view.getTotalUsersLabel().setText(
                String.valueOf(totalUsers)
        );
    }
}
