package controller;

import view.Dashboardforuser;
import view.UserprofileFrame;
import view.Settingforuser;
import view.Categoriesforusers;
import view.ProductFeatureNew;
import view.Shoppingcartforuser;
import view.Whislistforuserframe;
import view.OrderDetailsforuser;
import view.Couponsforuser_Activebutton;
import view.ReturnandRefundsforuser;
import view.LoginFram;

import javax.swing.JPopupMenu;
import javax.swing.JMenuItem;

public class DashboardforuserController {

    private final Dashboardforuser view;

    public DashboardforuserController(Dashboardforuser view) {

        this.view = view;

        // DASHBOARD
        view.getDashboardButton().addActionListener(e -> {
            view.setVisible(true);
        });

        // CATEGORIES
        view.getCategoriesSidebarButton().addActionListener(e ->
                openCategories());

        view.getCategoriesShortcutButton().addActionListener(e ->
                openCategories());

        // PRODUCTS
        view.getProductsButton().addActionListener(e ->
                openProducts());

        // CART
        view.getCartButton().addActionListener(e ->
                openCart());

        // WISHLIST
        view.getWishlistButton().addActionListener(e ->
                openWishlist());

        view.getWishlistShortcutButton().addActionListener(e ->
                openWishlist());

        // ORDERS
        view.getOrdersButton().addActionListener(e ->
                openOrders());

        view.getOrdersShortcutButton().addActionListener(e ->
                openOrders());

        // COUPONS
        view.getCouponsSidebarButton().addActionListener(e ->
                openCoupons());

        view.getCouponsShortcutButton().addActionListener(e ->
                openCoupons());

        // RETURNS AND REFUNDS
        view.getReturnsButton().addActionListener(e ->
                openReturns());

        // PROFILE
        view.getProfileButton().addActionListener(e ->
                openProfile());

        // SETTINGS
        view.getSettingsButton().addActionListener(e ->
                openSettings());

        // NOTIFICATIONS
        view.getNotificationButton().addActionListener(e ->
                showNotifications());

        // LOGOUT
        view.getLogoutButton().addActionListener(e ->
                logout());
    }

    private void openCategories() {
        new Categoriesforusers().setVisible(true);
        view.dispose();
    }

    private void openProducts() {
        new ProductFeatureNew().setVisible(true);
        view.dispose();
    }

    private void openCart() {
        new Shoppingcartforuser().setVisible(true);
        view.dispose();
    }

    private void openWishlist() {
        new Whislistforuserframe().setVisible(true);
        view.dispose();
    }

    private void openOrders() {
        new OrderDetailsforuser().setVisible(true);
        view.dispose();
    }

    private void openCoupons() {
        new Couponsforuser_Activebutton().setVisible(true);
        view.dispose();
    }

    private void openReturns() {
        new ReturnandRefundsforuser().setVisible(true);
        view.dispose();
    }

    public void openProfile() {
        new UserprofileFrame().setVisible(true);
        view.dispose();
    }

    private void openSettings() {
        new Settingforuser().setVisible(true);
        view.dispose();
    }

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

    private void logout() {
        new LoginFram().setVisible(true);
        view.dispose();
    }
}