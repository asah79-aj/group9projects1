
package controller;

import view.Dashboardforuser;
import view.PaymentsforUser;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.CartModel;
import model.CartItem;
import model.Product;
import model.User;
import model.UserSession;
import java.util.List;

public class PaymentController {

    private final PaymentsforUser view;
    private String selectedMethod = "";

    private Product checkoutProduct;
    private String checkoutColour = "";
    private int checkoutQuantity = 1;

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

    // Connect all buttons
    private void attachListeners() {

        view.getEsewaButton().addActionListener(e ->
                selectPayment("eSewa"));

        view.getKhaltiButton().addActionListener(e ->
                selectPayment("Khalti"));

        view.getCashOnDeliveryButton().addActionListener(e ->
                selectPayment("Cash on Delivery"));

        view.getCardButton().addActionListener(e ->
                selectPayment("Credit / Debit Card"));

        view.getPayButton().addActionListener(e ->
                confirmPayment());

        view.getCancelButton().addActionListener(e ->
                cancelPayment());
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

    // BUY NOW: Show only selected product
    private void loadBuyNowOrderSummary() {

        if (checkoutProduct == null) {
            JOptionPane.showMessageDialog(view,
                    "No product selected.");
            return;
        }

        if (checkoutQuantity <= 0) {
            JOptionPane.showMessageDialog(view,
                    "Invalid product quantity.");
            return;
        }

        DefaultTableModel tableModel =
                new DefaultTableModel(
                        new String[]{"Product", "Amount"}, 0
                );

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

    // BUY ALL: Show every product in cart
    private void loadCartOrderSummary() {

        User user = UserSession.getCurrentUser();

        if (user == null) {
            JOptionPane.showMessageDialog(view,
                    "Please log in to view your cart.");
            return;
        }

        try {

            CartModel cartModel = new CartModel();

            List<CartItem> items =
                    cartModel.getCartItems(user.getId());

            DefaultTableModel tableModel =
                    new DefaultTableModel(
                            new String[]{"Product", "Amount"}, 0
                    );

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
                JOptionPane.showMessageDialog(view,
                        "Your cart is empty.");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(view,
                    "Unable to load order summary: "
                    + e.getMessage());

            e.printStackTrace();
        }
    }

    // Calculate subtotal and total
    private void updateTotal(double subtotal) {

        double delivery = 0;
        double discount = 0;

        double total = subtotal + delivery - discount;

        view.getSubtotalField().setText(
                String.format("Rs. %.2f", subtotal));

        view.getDeliveryField().setText(
                String.format("Rs. %.2f", delivery));

        view.getDiscountField().setText(
                String.format("Rs. %.2f", discount));

        view.getTotalField().setText(
                String.format("Rs. %.2f", total));
    }

    // Confirm payment selection
    private void confirmPayment() {

        if (selectedMethod.isEmpty()) {
            JOptionPane.showMessageDialog(view,
                    "Please select a payment method.");
            return;
        }

        JOptionPane.showMessageDialog(view,
                "Selected Payment Method: " + selectedMethod
                + "\nPayment method selected successfully.");
    }

    // Cancel payment and return to Dashboard
    private void cancelPayment() {

        int choice = JOptionPane.showConfirmDialog(
                view,
                "Are you sure you want to cancel payment and return to Dashboard?",
                "Cancel Payment",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            view.dispose();

            Dashboardforuser dashboard = new Dashboardforuser();
            dashboard.setLocationRelativeTo(null);
            dashboard.setVisible(true);
        }
    }
}
