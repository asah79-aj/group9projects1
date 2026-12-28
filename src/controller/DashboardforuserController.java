
package controller;

import view.Dashboardforuser;
import view.UserprofileFrame;
import view.Settingforuser;

import javax.swing.JPopupMenu;
import javax.swing.JMenuItem;

public class DashboardforuserController {

    private final Dashboardforuser view;

    public DashboardforuserController(Dashboardforuser view) {

        this.view = view;

        // PROFILE BUTTON
        this.view.getProfileButton()
                .addActionListener(e -> openProfile());

        // NOTIFICATION BUTTON
        this.view.getNotificationButton()
                .addActionListener(e -> showNotifications());

        // SETTINGS BUTTON
        this.view.getSettingsButton()
                .addActionListener(e -> openSettings());
    }

    // OPEN PROFILE PAGE
    public void openProfile() {
        new UserprofileFrame().setVisible(true);
        view.dispose();
    }

    // OPEN SETTINGS PAGE
    private void openSettings() {
        new Settingforuser().setVisible(true);
        view.dispose();
    }

    // SHOW NOTIFICATION POPUP
    private void showNotifications() {

        JPopupMenu popup = new JPopupMenu();

        JMenuItem title = new JMenuItem("Notifications");
        title.setEnabled(false);

        popup.add(title);
        popup.addSeparator();

        popup.add(new JMenuItem("No new notifications yet."));

        popup.show(
                view.getNotificationButton(),
                0,
                view.getNotificationButton().getHeight()
        );
    }
}
