
package controller;

import javax.swing.JFrame;
import javax.swing.JButton;

import view.OrderDetailsforuser;
import view.ViewOrderDetailsForUSER;
import view.OrderHistoryFramefoeUSER;
import view.OrderTrackingFrameforUSER;
import view.ProductReviewsFrameforUSER;

public class OrderDetailsNavigationController {

    private final JFrame currentPage;

    public OrderDetailsNavigationController(
            JFrame currentPage,
            JButton orderDetails,
            JButton orderHistory,
            JButton orderTracking,
            JButton productReviews) {

        this.currentPage = currentPage;

        orderDetails.addActionListener(e -> openOrderDetails());
        orderHistory.addActionListener(e -> openOrderHistory());
        orderTracking.addActionListener(e -> openOrderTracking());
        productReviews.addActionListener(e -> openProductReviews());
    }

    private void openPage(JFrame page) {
        page.setLocationRelativeTo(null);
        page.setVisible(true);
        currentPage.dispose();
    }

    private void openOrderDetails() {
        openPage(new ViewOrderDetailsForUSER());
    }

    private void openOrderHistory() {
        openPage(new OrderHistoryFramefoeUSER());
    }

    private void openOrderTracking() {
        openPage(new OrderTrackingFrameforUSER());
    }

    private void openProductReviews() {
        openPage(new ProductReviewsFrameforUSER());
    }

    // Back button navigation
    public static void goBack(JFrame currentPage) {
        OrderDetailsforuser orderPage = new OrderDetailsforuser();
        orderPage.setLocationRelativeTo(null);
        orderPage.setVisible(true);
        currentPage.dispose();
    }
}
