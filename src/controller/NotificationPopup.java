
package controller;

import javax.swing.JButton;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;

public class NotificationPopup {

    public static void showNotifications(JButton button) {

        JPopupMenu popup = new JPopupMenu();

        JMenuItem title = new JMenuItem("Notifications");
        title.setEnabled(false);
        popup.add(title);

        popup.addSeparator();

        JMenuItem message =
                new JMenuItem("No new notifications yet.");

        message.setEnabled(false);
        popup.add(message);

        popup.show(button, 0, button.getHeight());
    }

    public static void showNotificationSettings(JButton button) {

        JPopupMenu popup = new JPopupMenu();

        JMenuItem title =
                new JMenuItem("Notification Settings");

        title.setEnabled(false);
        popup.add(title);

        popup.addSeparator();

        JMenuItem order =
                new JMenuItem("Order Updates: Enabled");

        order.setEnabled(false);
        popup.add(order);

        JMenuItem delivery =
                new JMenuItem("Delivery Updates: Enabled");

        delivery.setEnabled(false);
        popup.add(delivery);

        JMenuItem offers =
                new JMenuItem("Offers and Promotions: Enabled");

        offers.setEnabled(false);
        popup.add(offers);

        popup.show(button, 0, button.getHeight());
    }
}
