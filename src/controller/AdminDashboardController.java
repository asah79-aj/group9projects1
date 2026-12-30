package controller;

import model.AdminDashboardModel;
import view.Dashboardforadmin;
import view.OrderSalesChart;
import java.util.List;
import model.Payment;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class AdminDashboardController {

    private final Dashboardforadmin view;
    private final AdminDashboardModel model;
    private OrderSalesChart salesChart;
    private javax.swing.Timer refreshTimer;

    public AdminDashboardController(Dashboardforadmin view) {

        this.view = view;
        this.model = new AdminDashboardModel();

        view.getDashboardButton().addActionListener(e -> {
            view.setVisible(true);
            view.toFront();
        });

        loadDashboardData();
        salesChart = new OrderSalesChart();

view.getOverallSalesChartPanel().setLayout(
        new java.awt.BorderLayout()
);

view.getOverallSalesChartPanel().add(
        salesChart,
        java.awt.BorderLayout.CENTER
);

view.getOverallSalesChartPanel().revalidate();
view.getOverallSalesChartPanel().repaint();

loadSalesChart();
// Automatically refresh dashboard every 10 seconds
refreshTimer = new javax.swing.Timer(10000, e -> {

    loadDashboardData();
    loadSalesChart();

});

refreshTimer.start();

// Stop timer when dashboard closes
view.addWindowListener(new WindowAdapter() {

    @Override
    public void windowClosed(WindowEvent e) {
        refreshTimer.stop();
    }

});
    }

    private void loadDashboardData() {

        // Total Users
        view.getTotalUsersLabel().setText(
                String.valueOf(model.getTotalUsers()));

        // Total Products
        view.getTotalProductsLabel().setText(
                String.valueOf(model.getTotalProducts()));

        // Total Orders
        view.getTotalOrdersLabel().setText(
                String.valueOf(model.getTotalOrders()));

        // Total Sales
        double totalSales = model.getTotalSales();

        view.getTotalSalesLabel().setText(
                String.format("Rs. %.2f", totalSales));
    }
    private void loadSalesChart() {

    List<Payment> sales = model.getSalesByOrder();

    salesChart.setSales(sales);
}
}