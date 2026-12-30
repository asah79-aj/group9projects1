
package controller;

import model.CartItem;
import model.CartModel;
import model.UserSession;
import view.Shoppingcartforuser;
import view.CheckoutForUSER;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.util.List;

public class CartController {

    private final Shoppingcartforuser view;
    private final CartModel cartModel;
    private int userId;

    public CartController(Shoppingcartforuser view) {

        this.view = view;
        this.cartModel = new CartModel();

        if (UserSession.getCurrentUser() == null) {
            JOptionPane.showMessageDialog(view,
                    "Please login first.");
            view.dispose();
            return;
        }

        userId = UserSession.getCurrentUser().getId();

        // Connect BUY ALL button
        view.getBuyAllButton().addActionListener(e -> buyAll());

        // Set cart layout
        view.getCartItemsPanel().setLayout(
                new BoxLayout(view.getCartItemsPanel(), BoxLayout.Y_AXIS));

        view.getCartItemsPanel().setBackground(
                new Color(180, 215, 250));

        loadCart();
    }

    // Load all cart products
    private void loadCart() {

        JPanel panel = view.getCartItemsPanel();
        panel.removeAll();

        List<CartItem> items = cartModel.getCartItems(userId);

        if (items == null || items.isEmpty()) {

            JLabel emptyLabel = new JLabel(
                    "Your cart is empty. Add some products!");

            emptyLabel.setFont(new Font("Segoe UI", Font.BOLD, 17));
            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            panel.add(Box.createVerticalStrut(30));
            panel.add(emptyLabel);

        } else {

            double total = 0;

            for (CartItem item : items) {

                panel.add(createCartCard(item));
                panel.add(Box.createVerticalStrut(12));

                total += item.getSubtotal();
            }

            JLabel totalLabel = new JLabel(
                    "Total Amount: Rs. "
                    + String.format("%.2f", total));

            totalLabel.setFont(
                    new Font("Segoe UI", Font.BOLD, 20));

            totalLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

            panel.add(Box.createVerticalStrut(15));
            panel.add(totalLabel);
        }

        panel.revalidate();
        panel.repaint();
    }

    // Create individual cart product card
    private JPanel createCartCard(CartItem item) {

        JPanel card = new JPanel(new BorderLayout(12, 8));

        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(190, 190, 190)),
                new EmptyBorder(10, 10, 10, 10)));

        card.setMaximumSize(new Dimension(580, 155));
        card.setPreferredSize(new Dimension(580, 155));

        // Product image
        JLabel imageLabel = new JLabel();

        imageLabel.setPreferredSize(
                new Dimension(110, 110));

        String imagePath = item.getProduct().getImagePath();

        if (imagePath != null && !imagePath.trim().isEmpty()) {

            File file = new File(imagePath);

            if (file.exists()) {

                ImageIcon icon = new ImageIcon(imagePath);

                Image image = icon.getImage().getScaledInstance(
                        100, 100, Image.SCALE_SMOOTH);

                imageLabel.setIcon(new ImageIcon(image));

            } else {
                imageLabel.setText("No Image");
            }

        } else {
            imageLabel.setText("No Image");
        }

        card.add(imageLabel, BorderLayout.WEST);

        // Product information
        JPanel details = new JPanel();

        details.setLayout(
                new BoxLayout(details, BoxLayout.Y_AXIS));

        details.setBackground(Color.WHITE);

        JLabel name = new JLabel(
                item.getProduct().getProductName());

        name.setFont(
                new Font("Segoe UI", Font.BOLD, 16));

        JLabel category = new JLabel(
                "Category: " + item.getProduct().getCategory());

        JLabel price = new JLabel(
                "Price: Rs. " + item.getProduct().getPrice());

        JLabel colour = new JLabel(
                "Colour: " + item.getSelectedColour());

        JLabel subtotal = new JLabel(
                "Subtotal: Rs. "
                + String.format("%.2f", item.getSubtotal()));

        details.add(name);
        details.add(Box.createVerticalStrut(5));
        details.add(category);
        details.add(price);
        details.add(colour);
        details.add(subtotal);

        card.add(details, BorderLayout.CENTER);

        // Quantity and remove controls
        JPanel controls = new JPanel();

        controls.setLayout(
                new BoxLayout(controls, BoxLayout.Y_AXIS));

        controls.setBackground(Color.WHITE);

        JPanel quantityPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 5, 2));

        quantityPanel.setBackground(Color.WHITE);

        JButton minus = new JButton("-");

        JLabel quantity = new JLabel(
                String.valueOf(item.getQuantity()));

        JButton plus = new JButton("+");

        minus.addActionListener(e ->
                changeQuantity(item, item.getQuantity() - 1));

        plus.addActionListener(e ->
                changeQuantity(item, item.getQuantity() + 1));

        quantityPanel.add(minus);
        quantityPanel.add(quantity);
        quantityPanel.add(plus);

        JButton remove = new JButton("Remove");

        remove.setForeground(Color.RED);

        remove.addActionListener(e -> removeItem(item));

        controls.add(quantityPanel);
        controls.add(Box.createVerticalStrut(12));
        controls.add(remove);

        card.add(controls, BorderLayout.EAST);

        return card;
    }

    // Update product quantity
    private void changeQuantity(CartItem item, int newQuantity) {

        if (newQuantity < 1) {

            JOptionPane.showMessageDialog(view,
                    "Quantity cannot be less than 1.");

            return;
        }

        if (newQuantity > item.getProduct().getStock()) {

            JOptionPane.showMessageDialog(view,
                    "Only " + item.getProduct().getStock()
                    + " items are available.");

            return;
        }

        boolean updated = cartModel.updateQuantity(
                userId, item.getId(), newQuantity);

        if (updated) {
            loadCart();
        } else {
            JOptionPane.showMessageDialog(view,
                    "Could not update quantity.");
        }
    }

    // Remove product from cart
    private void removeItem(CartItem item) {

        int choice = JOptionPane.showConfirmDialog(
                view,
                "Remove this product from your cart?",
                "Confirm Removal",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {

            boolean removed = cartModel.removeProduct(
                    userId, item.getId());

            if (removed) {

                JOptionPane.showMessageDialog(view,
                        "Product removed from cart.");

                loadCart();

            } else {

                JOptionPane.showMessageDialog(view,
                        "Could not remove product.");
            }
        }
    }

    // BUY ALL: Open checkout with all cart products
    private void buyAll() {

        List<CartItem> items = cartModel.getCartItems(userId);

        if (items == null || items.isEmpty()) {

            JOptionPane.showMessageDialog(view,
                    "Your cart is empty. Please add products first.");

            return;
        }

        // Pass current cart page to checkout
        CheckoutForUSER checkoutPage =
                new CheckoutForUSER(view);

        checkoutPage.setLocationRelativeTo(null);
        checkoutPage.setVisible(true);

        // Hide cart page
        // Checkout Cancel will reopen this page
        view.setVisible(false);
    }
}
