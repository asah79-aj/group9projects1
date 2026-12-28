package controller;

import model.AdminDashboardModel;
import view.Dashboardforadmin;
import view.ADMINPROFILE;
import view.SettingsAdmin;

public class AdminDashboardController {

    private final Dashboardforadmin view;
    private final AdminDashboardModel model;

    private ADMINPROFILE profile;
    private SettingsAdmin settings;

    public AdminDashboardController(Dashboardforadmin view) {

        this.view = view;
        this.model = new AdminDashboardModel();

        loadDashboardData();

        // Profile button
        view.getProfileButton().addActionListener(e ->
                openAdminProfile());

        // Dashboard button
        view.getDashboardButton().addActionListener(e -> {
            view.setVisible(true);
            view.toFront();
        });

        // Settings button
        view.getSettingsButton().addActionListener(e ->
                openSettings());
    }

    private void loadDashboardData() {

        int totalUsers = model.getTotalUsers();

        view.getTotalUsersLabel().setText(
                String.valueOf(totalUsers));
    }

    // Open Admin Profile
    private void openAdminProfile() {

        if (profile != null && profile.isDisplayable()) {
            profile.setVisible(true);
            profile.toFront();
            return;
        }

        profile = new ADMINPROFILE();

        profile.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                profile = null;
                view.setVisible(true);
                view.toFront();
            }
        });

        profile.setVisible(true);
    }

    // Open Admin Settings
    private void openSettings() {

        if (settings != null && settings.isDisplayable()) {
            settings.setVisible(true);
            settings.toFront();
            return;
        }

        settings = new SettingsAdmin();

        settings.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                settings = null;
                view.setVisible(true);
                view.toFront();
            }
        });

        settings.setVisible(true);
    }
    
}