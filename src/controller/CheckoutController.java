
package controller;

import model.ShippingInfo;
import model.Product;
import view.CheckoutForUSER;
import view.PaymentsforUser;

import javax.swing.JOptionPane;
import javax.swing.JFrame;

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
    }

    private void continueToPayment() {

        String name = view.getNameField().getText().trim();
        String email = view.getEmailField().getText().trim();
        String phone = view.getPhoneField().getText().trim();
        String country = view.getCountryField().getText().trim();
        String province = view.getProvinceField().getText().trim();
        String district = view.getDistrictField().getText().trim();
        String city = view.getCityField().getText().trim();
        String landmark = view.getLandmarkField().getText().trim();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty()
                || country.isEmpty() || province.isEmpty()
                || district.isEmpty() || city.isEmpty()
                || landmark.isEmpty()) {

            JOptionPane.showMessageDialog(view,
                    "Please fill in all delivery details.");
            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@gmail\\.com$")) {
            JOptionPane.showMessageDialog(view,
                    "Please enter a valid Gmail address.");
            return;
        }

        if (!phone.matches("\\+977\\d{10}")) {
            JOptionPane.showMessageDialog(view,
                    "Enter a valid phone number, e.g. +97798XXXXXXXX.");
            return;
        }

        if (!agreementAccepted) {
            JOptionPane.showMessageDialog(view,
                    "Please accept the Terms and Conditions.");
            return;
        }

        ShippingInfo shippingInfo = new ShippingInfo(
                name, email, phone, country,
                province, district, city, landmark
        );

        PaymentsforUser paymentPage;

        // BUY NOW: only the selected product
        if (view.isBuyNowCheckout()) {

            Product product = view.getCheckoutProduct();

            paymentPage = new PaymentsforUser(
                    shippingInfo,
                    product,
                    view.getCheckoutColour(),
                    view.getCheckoutQuantity()
            );

        } else {

            // BUY ALL: all products from cart
            paymentPage = new PaymentsforUser(shippingInfo);
        }

        paymentPage.setLocationRelativeTo(null);
        paymentPage.setVisible(true);

        view.dispose();
    }

    private void cancelCheckout() {

        view.dispose();

        if (previousPage != null) {
            previousPage.setVisible(true);
        }
    }
}
