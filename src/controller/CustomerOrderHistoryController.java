
package controller;

import dao.RecentOrderDAO;
import model.RecentOrderModel;
import model.User;
import model.UserSession;
import view.OrderHistoryFramefoeUSER;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.util.List;

public class CustomerOrderHistoryController {

    private final OrderHistoryFramefoeUSER view;
    private final RecentOrderDAO orderDAO;

    public CustomerOrderHistoryController(
            OrderHistoryFramefoeUSER view) {

        this.view = view;
        this.orderDAO = new RecentOrderDAO();

        loadOrderHistory();
    }

    private void loadOrderHistory() {

        User user = UserSession.getCurrentUser();

        if (user == null) {
            JOptionPane.showMessageDialog(
                    view,
                    "Please login first."
            );
            return;
        }

        List<RecentOrderModel> orders =
                orderDAO.getOrdersByUserId(user.getId());

        String[] columns = {
            "S.N",
            "Order ID",
            "Product Details",
            "Quantity",
            "Amount",
            "Payment",
            "Status",
            "Order Date",
            "Estimated Delivery"
        };

        DefaultTableModel model =
                new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(
                    int row, int column) {
                return false;
            }
        };

        SimpleDateFormat dateFormat =
                new SimpleDateFormat("dd-MM-yyyy");

        int serial = 1;

        for (RecentOrderModel order : orders) {

            String orderDate = "";

            if (order.getOrderDate() != null) {
                orderDate = dateFormat.format(
                        order.getOrderDate());
            }

            String deliveryDate = "Not set";

            if (order.getEstimatedDeliveryDate() != null) {
                deliveryDate = dateFormat.format(
                        order.getEstimatedDeliveryDate());
            }

            model.addRow(new Object[]{
                serial++,
                "ORD" + order.getOrderId(),
                order.getProductName(),
                order.getQuantity(),
                String.format(
                        "Rs. %.2f",
                        order.getTotalAmount()),
                order.getPaymentMethod(),
                order.getOrderStatus(),
                orderDate,
                deliveryDate
            });
        }

        JTable table = view.getOrderHistoryTable();

        table.setModel(model);
        table.setRowHeight(35);
        table.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF);

        // Set column widths
        int[] widths = {
            45, 100, 250, 70, 110,
            110, 180, 110, 130
        };

        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel()
                    .getColumn(i)
                    .setPreferredWidth(widths[i]);
        }

        if (orders.isEmpty()) {
            JOptionPane.showMessageDialog(
                    view,
                    "You have not placed any orders yet."
            );
        }
    }
}
