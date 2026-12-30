
package controller;

import dao.RecentOrderDAO;
import model.RecentOrderModel;
import model.User;
import model.UserSession;
import view.ViewOrderDetailsForUSER;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

public class CustomerOrderDetailsController {

    private final ViewOrderDetailsForUSER view;
    private final RecentOrderDAO orderDAO;

    public CustomerOrderDetailsController(ViewOrderDetailsForUSER view) {

        this.view = view;
        this.orderDAO = new RecentOrderDAO();

        loadCustomerOrders();
    }

    // LOAD CUSTOMER ORDERS
    private void loadCustomerOrders() {

        User user = UserSession.getCurrentUser();

        if (user == null) {
            JOptionPane.showMessageDialog(view,
                    "Please login first.");
            return;
        }

        List<RecentOrderModel> orders =
                orderDAO.getOrdersByUserId(user.getId());

        if (orders == null || orders.isEmpty()) {
            JOptionPane.showMessageDialog(view,
                    "You have not placed any orders yet.");
            return;
        }

        // DISPLAY LATEST ORDER
        RecentOrderModel order = orders.get(0);

        view.getOrderIdField().setText(
                "ORD" + order.getOrderId());

        // PRODUCT DETAILS
        DefaultTableModel tableModel =
                new DefaultTableModel(
                        new String[]{"Product Details", "Value"}, 0) {

                    @Override
                    public boolean isCellEditable(
                            int row, int column) {
                        return false;
                    }
                };

        tableModel.addRow(new Object[]{
            "Product", order.getProductName()
        });

        tableModel.addRow(new Object[]{
            "Quantity", order.getQuantity()
        });

        tableModel.addRow(new Object[]{
            "Payment Method", order.getPaymentMethod()
        });

        view.getOrderTable().setModel(tableModel);

        // ORDER SUMMARY
        double discount = order.getDiscountAmount();

        double total = order.getTotalAmount();

        // Recover subtotal from final total and saved discount.
        double subtotal = total + discount;

        view.getSubtotalField().setText(
                String.format("Rs. %.2f", subtotal));

        view.getDeliveryField().setText("Rs. 0.00");

        view.getDiscountField().setText(
                String.format("Rs. %.2f", discount));

        view.getTotalField().setText(
                String.format("Rs. %.2f", total));

        // DISPLAY PROMO CODE
        String promoCode = order.getPromoCode();

        if (promoCode == null || promoCode.trim().isEmpty()) {

            view.getPromoCodeField().setText("No coupon applied");

        } else {

            view.getPromoCodeField().setText(promoCode);
        }

        // DELIVERY ADDRESS AND ESTIMATED DATE
        JPanel addressPanel = view.getAddressPanel();

        addressPanel.removeAll();
        addressPanel.setLayout(new BorderLayout());

        String address = order.getDeliveryAddress() == null
                ? "Address not available"
                : order.getDeliveryAddress();

        String deliveryDate =
                order.getEstimatedDeliveryDate() == null
                ? "To be confirmed"
                : new SimpleDateFormat("dd-MM-yyyy")
                        .format(order.getEstimatedDeliveryDate());

        JLabel addressLabel = new JLabel(
                "<html><b>Delivery Address</b><br><br>"
                + address
                + "<br><br><b>Estimated Delivery</b><br>"
                + deliveryDate
                + "</html>");

        addressLabel.setVerticalAlignment(
                SwingConstants.TOP);

        addressPanel.add(addressLabel, BorderLayout.NORTH);

        addressPanel.revalidate();
        addressPanel.repaint();

        // UPDATE ORDER PROGRESS
        updateOrderProgress(order.getOrderStatus());
    }

    // UPDATE ORDER PROGRESS
    private void updateOrderProgress(String status) {

        JRadioButton[] progressButtons = {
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

        for (JRadioButton button : progressButtons) {
            group.add(button);
            button.setEnabled(false);
        }

        int currentStage = -1;

        for (int i = 0; i < statuses.length; i++) {

            if (statuses[i].equalsIgnoreCase(status)) {
                currentStage = i;
                break;
            }
        }

        for (int i = 0; i < progressButtons.length; i++) {

            progressButtons[i].setSelected(
                    i == currentStage);
        }
    }
}
