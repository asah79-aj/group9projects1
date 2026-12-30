
package controller;

import view.Dashboardforuser;
import view.PaymentsforUser;
import view.ConfirmforUser;

import dao.RecentOrderDAO;
import model.RecentOrderModel;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import model.CartModel;
import model.CartItem;
import model.Product;
import model.User;
import model.UserSession;
import model.ShippingInfo;

import java.util.List;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PaymentController {

    private final PaymentsforUser view;
    private String selectedMethod = "";

    private Product checkoutProduct;
    private String checkoutColour = "";
    private int checkoutQuantity = 1;

    private double totalAmount = 0;

    private final RecentOrderDAO orderDAO = new RecentOrderDAO();

    // BUY ALL constructor
    public PaymentController(PaymentsforUser view) {
        this.view = view;
        attachListeners();
        loadCartOrderSummary();
    }

    // BUY NOW constructor
    public PaymentController(
            PaymentsforUser view,
            Product product,
            String colour,
            int quantity) {

        this.view = view;
        this.checkoutProduct = product;
        this.checkoutColour = colour;
        this.checkoutQuantity = quantity;

        attachListeners();
        loadBuyNowOrderSummary();
    }

    // Attach button actions
    private void attachListeners() {

        view.getEsewaButton().addActionListener(
                e -> selectPayment("eSewa"));

        view.getKhaltiButton().addActionListener(
                e -> selectPayment("Khalti"));

        view.getCashOnDeliveryButton().addActionListener(
                e -> selectPayment("Cash on Delivery"));

        view.getCardButton().addActionListener(
                e -> selectPayment("Credit / Debit Card"));

        view.getPayButton().addActionListener(
                e -> confirmPayment());

        view.getCancelButton().addActionListener(
                e -> cancelPayment());
    }

    // Select payment method
    private void selectPayment(String method) {

        selectedMethod = method;

        view.getEsewaButton().setText("");
        view.getKhaltiButton().setText("");
        view.getCashOnDeliveryButton().setText("");
        view.getCardButton().setText("");

        switch (method) {
            case "eSewa":
                view.getEsewaButton().setText("✓");
                break;

            case "Khalti":
                view.getKhaltiButton().setText("✓");
                break;

            case "Cash on Delivery":
                view.getCashOnDeliveryButton().setText("✓");
                break;

            case "Credit / Debit Card":
                view.getCardButton().setText("✓");
                break;
        }
    }

    // Load selected product for BUY NOW
    private void loadBuyNowOrderSummary() {

        if (checkoutProduct == null) {
            JOptionPane.showMessageDialog(view, "No product selected.");
            return;
        }

        if (checkoutQuantity <= 0) {
            JOptionPane.showMessageDialog(view, "Invalid product quantity.");
            return;
        }

        DefaultTableModel tableModel =
                new DefaultTableModel(
                        new String[]{"Product", "Amount"}, 0);

        double subtotal =
                checkoutProduct.getPrice() * checkoutQuantity;

        String productDetails =
                checkoutProduct.getProductName()
                + " | Colour: " + checkoutColour
                + " | Qty: " + checkoutQuantity;

        tableModel.addRow(new Object[]{
            productDetails,
            String.format("Rs. %.2f", subtotal)
        });

        view.getOrderTable().setModel(tableModel);

        updateTotal(subtotal);
    }

    // Load all cart products for BUY ALL
    private void loadCartOrderSummary() {

        User user = UserSession.getCurrentUser();

        if (user == null) {
            JOptionPane.showMessageDialog(
                    view,
                    "Please log in to view your cart.");
            return;
        }

        try {

            CartModel cartModel = new CartModel();

            List<CartItem> items =
                    cartModel.getCartItems(user.getId());

            DefaultTableModel tableModel =
                    new DefaultTableModel(
                            new String[]{"Product", "Amount"}, 0);

            double subtotal = 0;

            for (CartItem item : items) {

                double itemTotal = item.getSubtotal();

                subtotal += itemTotal;

                String productDetails =
                        item.getProduct().getProductName()
                        + " | Colour: " + item.getSelectedColour()
                        + " | Qty: " + item.getQuantity();

                tableModel.addRow(new Object[]{
                    productDetails,
                    String.format("Rs. %.2f", itemTotal)
                });
            }

            view.getOrderTable().setModel(tableModel);

            updateTotal(subtotal);

            if (items.isEmpty()) {
                JOptionPane.showMessageDialog(
                        view,
                        "Your cart is empty.");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    view,
                    "Unable to load order summary: " + e.getMessage());

            e.printStackTrace();
        }
    }

    // Calculate total amount
    private void updateTotal(double subtotal) {

        double delivery = 0;
        double discount = 0;

        double total = subtotal + delivery - discount;

        totalAmount = total;

        view.getSubtotalField().setText(
                String.format("Rs. %.2f", subtotal));

        view.getDeliveryField().setText(
                String.format("Rs. %.2f", delivery));

        view.getDiscountField().setText(
                String.format("Rs. %.2f", discount));

        view.getTotalField().setText(
                String.format("Rs. %.2f", total));
    }

    // Confirm payment and save order
    private void confirmPayment() {

        if (selectedMethod.isEmpty()) {
            JOptionPane.showMessageDialog(
                    view, "Please select a payment method.");
            return;
        }

        if (totalAmount <= 0) {
            JOptionPane.showMessageDialog(
                    view,
                    "Your order amount is invalid or your cart is empty.");
            return;
        }

        User user = UserSession.getCurrentUser();

        if (user == null) {
            JOptionPane.showMessageDialog(
                    view, "Please log in before placing an order.");
            return;
        }

        ShippingInfo shippingInfo = view.getShippingInfo();

        if (shippingInfo == null) {
            JOptionPane.showMessageDialog(
                    view, "Delivery information is missing.");
            return;
        }

        // Prepare delivery address
        StringBuilder address = new StringBuilder();

        String[] addressParts = {
            shippingInfo.getCountry(),
            shippingInfo.getProvince(),
            shippingInfo.getDistrict(),
            shippingInfo.getCity(),
            shippingInfo.getLandmark()
        };

        for (String part : addressParts) {

            if (part != null && !part.trim().isEmpty()) {

                if (address.length() > 0) {
                    address.append(", ");
                }

                address.append(part.trim());
            }
        }

        // Prepare product details for database
        StringBuilder productDetails = new StringBuilder();
        int totalQuantity = 0;

        if (checkoutProduct != null) {

            // BUY NOW: save only selected product
            productDetails.append(checkoutProduct.getProductName())
                    .append(" | Colour: ")
                    .append(checkoutColour)
                    .append(" | Qty: ")
                    .append(checkoutQuantity);

            totalQuantity = checkoutQuantity;

        } else {

            // BUY ALL: save all cart products
            try {

                CartModel cartModel = new CartModel();

                List<CartItem> items =
                        cartModel.getCartItems(user.getId());

                if (items == null || items.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            view, "Your cart is empty.");
                    return;
                }

                for (CartItem item : items) {

                    if (productDetails.length() > 0) {
                        productDetails.append("; ");
                    }

                    productDetails.append(
                            item.getProduct().getProductName())
                            .append(" | Colour: ")
                            .append(item.getSelectedColour())
                            .append(" | Qty: ")
                            .append(item.getQuantity());

                    totalQuantity += item.getQuantity();
                }

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                        view,
                        "Unable to read cart: " + e.getMessage());
                return;
            }
        }

        // Create order model
        RecentOrderModel order = new RecentOrderModel();

        order.setUserId(user.getId());
        order.setCustomerName(user.getFullName());
        order.setCustomerEmail(user.getEmail());
        order.setProductName(productDetails.toString());
        order.setQuantity(totalQuantity);
        order.setTotalAmount(totalAmount);
        order.setOrderStatus("Order Placed");
        order.setPaymentMethod(selectedMethod);
        order.setDeliveryAddress(address.toString());

        // Save order into MySQL
        int savedOrderId = orderDAO.saveOrder(order);

        if (savedOrderId <= 0) {

            JOptionPane.showMessageDialog(
                    view,
                    "Unable to save your order. Please try again.");

            return;
        }

        String orderNumber = "ORD" + savedOrderId;

        String orderDate =
                new SimpleDateFormat("dd-MM-yyyy")
                        .format(new Date());

        // Admin will set this date later
        String estimatedDelivery = "To be confirmed";

        ConfirmforUser confirmation = new ConfirmforUser(
                orderNumber,
                orderDate,
                selectedMethod,
                estimatedDelivery,
                address.toString(),
                totalAmount
        );

        confirmation.setLocationRelativeTo(null);
        confirmation.setVisible(true);

        view.dispose();
    }

    // Cancel payment
    private void cancelPayment() {

        int choice = JOptionPane.showConfirmDialog(
                view,
                "Are you sure you want to cancel payment and return to Dashboard?",
                "Cancel Payment",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            view.dispose();

            Dashboardforuser dashboard =
                    new Dashboardforuser();

            dashboard.setLocationRelativeTo(null);
            dashboard.setVisible(true);
        }
    }
}
