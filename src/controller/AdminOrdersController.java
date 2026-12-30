
package controller;

import dao.RecentOrderDAO;
import model.RecentOrderModel;
import view.orderAdmin;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

public class AdminOrdersController {

    private final orderAdmin view;
    private final RecentOrderDAO orderDAO;

    private final String[] statuses = {
        "Order Placed",
        "Order Packing",
        "Ready to Shipping",
        "Handed Over to Delivery Boy",
        "Received"
    };

    public AdminOrdersController(orderAdmin view) {

        this.view = view;
        this.orderDAO = new RecentOrderDAO();

        loadOrders();

        view.getSearchOrdersField().addActionListener(
                e -> searchOrders());
    }

    private void loadOrders() {

        DefaultTableModel model = new DefaultTableModel(
                new String[]{
                    "S.N",
                    "Order ID",
                    "Customer",
                    "Product",
                    "Quantity",
                    "Amount",
                    "Payment",
                    "Status",
                    "Order Date",
                    "Estimated Delivery Date"
                }, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 7 || column == 9;
            }
        };

        List<RecentOrderModel> orders = orderDAO.getAllOrders();

        SimpleDateFormat dateFormat =
                new SimpleDateFormat("dd-MM-yyyy");

        int serial = 1;

        for (RecentOrderModel order : orders) {

            String orderDate = "";

            if (order.getOrderDate() != null) {
                orderDate = dateFormat.format(order.getOrderDate());
            }

            String deliveryDate = "";

            if (order.getEstimatedDeliveryDate() != null) {
                deliveryDate = dateFormat.format(
                        order.getEstimatedDeliveryDate());
            }

            model.addRow(new Object[]{
                serial++,
                order.getOrderId(),
                order.getCustomerName(),
                order.getProductName(),
                order.getQuantity(),
                String.format("Rs. %.2f", order.getTotalAmount()),
                order.getPaymentMethod(),
                order.getOrderStatus(),
                orderDate,
                deliveryDate
            });
        }

        JTable table = view.getOrdersTable();

        table.setModel(model);
        table.setRowHeight(35);

        // Editable status dropdown
        JComboBox<String> statusCombo = new JComboBox<>(statuses);

        table.getColumnModel()
                .getColumn(7)
                .setCellEditor(new DefaultCellEditor(statusCombo));

        // Save status changes to database
        model.addTableModelListener(e -> {

            if (e.getType() == javax.swing.event.TableModelEvent.UPDATE
                    && e.getColumn() == 7) {

                int row = e.getFirstRow();

                if (row >= 0) {

                    int orderId = (int) model.getValueAt(row, 1);

                    String status =
                            model.getValueAt(row, 7).toString();

                    boolean updated =
                            orderDAO.updateOrderStatus(orderId, status);

                    if (!updated) {
                        JOptionPane.showMessageDialog(
                                view,
                                "Unable to update order status.");
                        loadOrders();
                    }
                }
            }
        });

        // Estimated delivery date editor
        table.getColumnModel()
                .getColumn(9)
                .setCellEditor(new DeliveryDateEditor());
    }

    private void searchOrders() {

        String keyword =
                view.getSearchOrdersField().getText()
                        .trim().toLowerCase();

        List<RecentOrderModel> orders = orderDAO.getAllOrders();

        DefaultTableModel model =
                (DefaultTableModel) view.getOrdersTable().getModel();

        model.setRowCount(0);

        SimpleDateFormat dateFormat =
                new SimpleDateFormat("dd-MM-yyyy");

        int serial = 1;

        for (RecentOrderModel order : orders) {

            String customer = order.getCustomerName() == null
                    ? "" : order.getCustomerName().toLowerCase();

            String orderId = String.valueOf(order.getOrderId());

            if (customer.contains(keyword)
                    || orderId.contains(keyword)) {

                String orderDate = order.getOrderDate() == null
                        ? "" : dateFormat.format(order.getOrderDate());

                String deliveryDate =
                        order.getEstimatedDeliveryDate() == null
                        ? "" : dateFormat.format(
                                order.getEstimatedDeliveryDate());

                model.addRow(new Object[]{
                    serial++,
                    order.getOrderId(),
                    order.getCustomerName(),
                    order.getProductName(),
                    order.getQuantity(),
                    String.format("Rs. %.2f", order.getTotalAmount()),
                    order.getPaymentMethod(),
                    order.getOrderStatus(),
                    orderDate,
                    deliveryDate
                });
            }
        }
    }

    // Date editor for admin
    private class DeliveryDateEditor extends DefaultCellEditor {

        private final JTextField dateField;

        public DeliveryDateEditor() {

            super(new JTextField());

            dateField = (JTextField) getComponent();

            dateField.setToolTipText("Enter date as dd-MM-yyyy");
        }

        @Override
        public Object getCellEditorValue() {

            return dateField.getText().trim();
        }

        @Override
        public boolean stopCellEditing() {

            String value = dateField.getText().trim();

            if (value.isEmpty()) {
                return super.stopCellEditing();
            }

            try {

                java.util.Date parsed =
                        new SimpleDateFormat("dd-MM-yyyy").parse(value);

                java.sql.Date sqlDate =
                        new java.sql.Date(parsed.getTime());

                int row = view.getOrdersTable().getEditingRow();

                int orderId = (int) view.getOrdersTable()
                        .getValueAt(row, 1);

                boolean updated =
                        orderDAO.updateEstimatedDeliveryDate(
                                orderId, sqlDate);

                if (!updated) {
                    JOptionPane.showMessageDialog(
                            view,
                            "Unable to save estimated delivery date.");
                    return false;
                }

                return super.stopCellEditing();

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                        view,
                        "Invalid date. Use dd-MM-yyyy.");
                return false;
            }
        }

        @Override
        public Component getTableCellEditorComponent(
                JTable table, Object value,
                boolean isSelected, int row, int column) {

            dateField.setText(value == null ? "" : value.toString());

            return dateField;
        }
    }
}
