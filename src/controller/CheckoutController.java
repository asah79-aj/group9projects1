
package controller;

import dao.CartDAO;
import dao.UserDAO;

import model.CartItem;
import model.Product;
import model.ShippingInfo;
import model.User;
import model.UserSession;

import view.CheckoutForUSER;
import view.PaymentsforUser;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.BorderFactory;

import java.awt.Font;
import java.awt.Component;
import java.util.List;

public class CheckoutController {

    private final CheckoutForUSER view;
    private final JFrame previousPage;

    private boolean agreementAccepted = false;

    public CheckoutController(CheckoutForUSER view, JFrame previousPage) {

        this.view = view;
        this.previousPage = previousPage;

        view.getContinueButton().addActionListener(e -> continueToPayment());

        view.getCancelButton().addActionListener(e -> cancelCheckout());

        view.getAgreementButton().setText("Accept Terms and Conditions");

        view.getAgreementButton().addActionListener(e -> {

            agreementAccepted = !agreementAccepted;

            view.getAgreementButton().setText(
                    agreementAccepted
                            ? "✓ Terms Accepted"
                            : "Accept Terms and Conditions"
            );
        });

        loadCustomerInformation();
        loadOrderSummary();
    }

    // =========================================
    // LOAD CUSTOMER INFORMATION
    // =========================================

    private void loadCustomerInformation() {

        User sessionUser = UserSession.getCurrentUser();

        if (sessionUser == null) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please login before checkout."
            );

            return;
        }

        UserDAO userDAO = new UserDAO();

        User user = userDAO.getUserProfile(sessionUser.getId());

        if (user == null) {
            user = sessionUser;
        }

        view.getNameField().setText(
                user.getFullName() == null ? "" : user.getFullName()
        );

        view.getEmailField().setText(
                user.getEmail() == null ? "" : user.getEmail()
        );

        // Phone number
        String phone = user.getPhone() == null ? "" : user.getPhone();

        phone = phone.trim();

        if (phone.startsWith("+977")) {
            phone = phone.substring(4).trim();
        } else if (phone.startsWith("977")) {
            phone = phone.substring(3).trim();
        }

        phone = phone.replaceAll("[^0-9]", "");

        if (phone.length() > 10) {
            phone = phone.substring(phone.length() - 10);
        }

        view.getPhoneField().setText("+977 " + phone);

        // Protect +977 and allow editing only mobile digits
        view.protectPhonePrefix();

        // Country is fixed
        view.getCountryField().setText("Nepal");
        view.getCountryField().setEditable(false);
        view.getCountryField().setFocusable(false);

        // Saved address
        view.getLandmarkField().setText(
                user.getDeliveryAddress() == null
                        ? ""
                        : user.getDeliveryAddress()
        );
    }

    // =========================================
    // LOAD ORDER SUMMARY
    // =========================================

    private void loadOrderSummary() {

        JPanel panel = view.getOrderSummaryPanel();

        panel.removeAll();

        panel.setLayout(
                new javax.swing.BoxLayout(
                        panel,
                        javax.swing.BoxLayout.Y_AXIS
                )
        );

        panel.setBorder(
                BorderFactory.createTitledBorder("Order Summary")
        );

        double subtotal = 0;

        // BUY NOW
        if (view.isBuyNowCheckout()) {

            Product product = view.getCheckoutProduct();

            if (product != null) {

                int quantity = view.getCheckoutQuantity();

                double unitPrice = product.getPrice();

                double itemSubtotal = unitPrice * quantity;

                subtotal += itemSubtotal;

                panel.add(createLabel(
                        "Product: " + product.getProductName()
                ));

                panel.add(createLabel(
                        "Quantity: " + quantity
                ));

                panel.add(createLabel(
                        String.format("Unit Price: Rs. %.2f", unitPrice)
                ));

                panel.add(createLabel(
                        String.format("Subtotal: Rs. %.2f", itemSubtotal)
                ));

                panel.add(createLabel(" "));
            }

        } else {

            // BUY ALL - CART
            User user = UserSession.getCurrentUser();

            if (user == null) {

                panel.add(createLabel("Please login to view your cart."));

            } else {

                CartDAO cartDAO = new CartDAO();

                List<CartItem> items =
                        cartDAO.getCartItems(user.getId());

                if (items == null || items.isEmpty()) {

                    panel.add(createLabel("Your cart is empty."));

                } else {

                    for (CartItem item : items) {

                        Product product = item.getProduct();

                        if (product == null) {
                            continue;
                        }

                        double unitPrice = product.getPrice();

                        double itemSubtotal = item.getSubtotal();

                        subtotal += itemSubtotal;

                        panel.add(createLabel(
                                "Product: " + product.getProductName()
                        ));

                        panel.add(createLabel(
                                "Quantity: " + item.getQuantity()
                        ));

                        panel.add(createLabel(
                                String.format(
                                        "Unit Price: Rs. %.2f",
                                        unitPrice
                                )
                        ));

                        panel.add(createLabel(
                                String.format(
                                        "Subtotal: Rs. %.2f",
                                        itemSubtotal
                                )
                        ));

                        panel.add(createLabel(" "));
                    }
                }
            }
        }

        double delivery = 0;
        double discount = 0;
        double total = subtotal + delivery - discount;

        panel.add(createLabel("--------------------------------"));

        panel.add(createLabel(
                String.format("Subtotal: Rs. %.2f", subtotal)
        ));

        panel.add(createLabel(
                String.format("Delivery: Rs. %.2f", delivery)
        ));

        panel.add(createLabel(
                String.format("Discount: Rs. %.2f", discount)
        ));

        JLabel totalLabel = createLabel(
                String.format("Final Total: Rs. %.2f", total)
        );

        totalLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        panel.add(totalLabel);

        panel.revalidate();
        panel.repaint();
    }

    // =========================================
    // CREATE SUMMARY LABEL
    // =========================================

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );

        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    // =========================================
    // CONTINUE TO PAYMENT
    // =========================================

    private void continueToPayment() {

        String name = view.getNameField().getText().trim();
        String email = view.getEmailField().getText().trim();
        String phone = view.getPhoneField().getText().trim();

        String province = view.getProvinceField().getText().trim();
        String district = view.getDistrictField().getText().trim();
        String city = view.getCityField().getText().trim();
        String landmark = view.getLandmarkField().getText().trim();

        if (name.isEmpty()
                || email.isEmpty()
                || phone.isEmpty()
                || province.isEmpty()
                || district.isEmpty()
                || city.isEmpty()
                || landmark.isEmpty()) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please fill in all delivery details."
            );

            return;
        }

        // Gmail validation
        if (!email.matches("^[A-Za-z0-9+_.-]+@gmail\\.com$")) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter a valid Gmail address."
            );

            return;
        }

        // Phone validation: +977 followed by exactly 10 digits
        if (!phone.matches("\\+977\\s\\d{10}")) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter exactly 10 mobile digits after +977.\n"
                    + "Example: +977 9812345678"
            );

            return;
        }

        if (!agreementAccepted) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please accept the Terms and Conditions."
            );

            return;
        }

        ShippingInfo shippingInfo = new ShippingInfo(
                name,
                email,
                phone,
                "Nepal",
                province,
                district,
                city,
                landmark
        );

        PaymentsforUser paymentPage;

        if (view.isBuyNowCheckout()) {

            paymentPage = new PaymentsforUser(
                    shippingInfo,
                    view.getCheckoutProduct(),
                    view.getCheckoutColour(),
                    view.getCheckoutQuantity()
            );

        } else {

            paymentPage = new PaymentsforUser(shippingInfo);
        }

        paymentPage.setLocationRelativeTo(null);
        paymentPage.setVisible(true);

        view.dispose();
    }

    // =========================================
    // CANCEL CHECKOUT
    // =========================================

    private void cancelCheckout() {

        view.dispose();

        if (previousPage != null) {
            previousPage.setVisible(true);
        }
    }
}
