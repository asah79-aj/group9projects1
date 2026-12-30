
package controller;

import dao.RecentOrderDAO;
import model.RecentOrderModel;
import model.User;
import model.UserSession;
import view.OrderTrackingFrameforUSER;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

public class CustomerOrderTrackingController {

    private final OrderTrackingFrameforUSER view;
    private final RecentOrderDAO orderDAO;

    public CustomerOrderTrackingController(
            OrderTrackingFrameforUSER view) {

        this.view = view;
        this.orderDAO = new RecentOrderDAO();

        loadTrackingDetails();
    }

    private void loadTrackingDetails() {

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

        if (orders == null || orders.isEmpty()) {
            JOptionPane.showMessageDialog(
                    view,
                    "You have not placed any orders yet."
            );
            return;
        }

        // Display the latest order
        RecentOrderModel order = orders.get(0);

        SimpleDateFormat dateFormat =
                new SimpleDateFormat("dd-MM-yyyy");

        String orderDate = order.getOrderDate() == null
                ? "Not available"
                : dateFormat.format(order.getOrderDate());

        String deliveryDate =
                order.getEstimatedDeliveryDate() == null
                ? "Not set by admin"
                : dateFormat.format(
                        order.getEstimatedDeliveryDate());

        // Display order ID
        JPanel idPanel = view.getOrderIDPanel();
        idPanel.removeAll();
        idPanel.setLayout(new BorderLayout());

        JLabel idLabel = new JLabel(
                "Order ID: ORD" + order.getOrderId()
        );

        idLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 20)
        );

        idPanel.add(idLabel, BorderLayout.CENTER);

        // Display dates
        view.getOrderDateField().setText(orderDate);
        view.getDeliveryDateField().setText(deliveryDate);

        // Display all order details in the tracking panel
        String[] columns = {"Order Information", "Details"};

        DefaultTableModel tableModel =
                new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(
                    int row, int column) {
                return false;
            }
        };

        tableModel.addRow(new Object[]{
            "Customer Name", order.getCustomerName()
        });

        tableModel.addRow(new Object[]{
            "Customer Email", order.getCustomerEmail()
        });

        tableModel.addRow(new Object[]{
            "Product Details", order.getProductName()
        });

        tableModel.addRow(new Object[]{
            "Quantity", order.getQuantity()
        });

        tableModel.addRow(new Object[]{
            "Total Amount",
            String.format("Rs. %.2f", order.getTotalAmount())
        });

        tableModel.addRow(new Object[]{
            "Payment Method", order.getPaymentMethod()
        });

        tableModel.addRow(new Object[]{
            "Delivery Address", order.getDeliveryAddress()
        });

        tableModel.addRow(new Object[]{
            "Order Status", order.getOrderStatus()
        });

        tableModel.addRow(new Object[]{
            "Order Date", orderDate
        });

        tableModel.addRow(new Object[]{
            "Estimated Delivery", deliveryDate
        });

        JTable table = new JTable(tableModel);

        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        table.getColumnModel().getColumn(0)
                .setPreferredWidth(160);

        table.getColumnModel().getColumn(1)
                .setPreferredWidth(430);

        JScrollPane scrollPane =
                new JScrollPane(table);

        JPanel trackingPanel = view.getMapPanel();

        trackingPanel.removeAll();
        trackingPanel.setLayout(new BorderLayout());
        trackingPanel.add(scrollPane, BorderLayout.CENTER);

        // Display current delivery progress
        setOrderProgress(order.getOrderStatus());

        trackingPanel.revalidate();
        trackingPanel.repaint();

        idPanel.revalidate();
        idPanel.repaint();
    }

    private void setOrderProgress(String status) {

        JRadioButton[] buttons = {
            view.getOrderPlacedButton(),
            view.getOrderPackingButton(),
            view.getReadyShippingButton(),
            view.getHandoverButton(),
            view.getReceivedButton()
        };

        String[] statuses = {
            "Order Placed",
            "Order Packing",
            "Ready to Shipping",
            "Handed Over to Delivery Boy",
            "Received"
        };

        ButtonGroup group = new ButtonGroup();

        for (JRadioButton button : buttons) {
            group.add(button);
            button.setEnabled(false);
            button.setSelected(false);
        }

        for (int i = 0; i < statuses.length; i++) {

            if (statuses[i].equalsIgnoreCase(status)) {
                buttons[i].setSelected(true);
                break;
            }
        }
    }
}
