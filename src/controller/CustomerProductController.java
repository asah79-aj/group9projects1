
package controller;

import dao.ProductDAO;
import model.Product;
import view.ProductFeatureNew;
import view.ProductDetails;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

public class CustomerProductController {

    private final ProductFeatureNew view;
    private final ProductDAO productDAO;
    private List<Product> allProducts = new ArrayList<>();

    public CustomerProductController(ProductFeatureNew view) {
        this.view = view;
        this.productDAO = new ProductDAO();

        loadProducts();
        setupFilters();
    }

    public void loadProducts() {
        allProducts = productDAO.getAllProducts();

        setupCategories();
        setupPriceRange();
        displayProducts(allProducts);
    }

    private void setupCategories() {
        JComboBox<String> combo = view.getCategoryComboBox();

        combo.removeAllItems();
        combo.addItem("All Categories");

        TreeSet<String> categories = new TreeSet<>();

        for (Product p : allProducts) {
            if (p.getCategory() != null) {
                categories.add(p.getCategory());
            }
        }

        for (String category : categories) {
            combo.addItem(category);
        }
        for (String category : categories) {
    combo.addItem(category);
}
        String selectedCategory = view.getSelectedCategory();

if (selectedCategory != null) {
    combo.setSelectedItem(selectedCategory);
}
    }

    private void setupPriceRange() {
        int maxPrice = 1;

        for (Product p : allProducts) {
            maxPrice = Math.max(
                    maxPrice,
                    (int) Math.ceil(p.getPrice())
            );
        }

        view.getPriceSlider().setMinimum(0);
        view.getPriceSlider().setMaximum(maxPrice);
        view.getPriceSlider().setValue(maxPrice);

        view.getPriceLabel().setText("Up to Rs. " + maxPrice);
    }

    private void setupFilters() {

        view.getSortComboBox().removeAllItems();
        view.getSortComboBox().addItem("Default");
        view.getSortComboBox().addItem("Price: Low to High");
        view.getSortComboBox().addItem("Price: High to Low");
        view.getSortComboBox().addItem("Name: A-Z");

        view.getSortComboBox().addActionListener(e -> applyFilters());

        view.getCategoryComboBox().addActionListener(e -> applyFilters());

        view.getPriceSlider().addChangeListener(e -> {
            int price = view.getPriceSlider().getValue();

            view.getPriceLabel().setText("Up to Rs. " + price);

            if (!view.getPriceSlider().getValueIsAdjusting()) {
                applyFilters();
            }
        });

        view.getSearchField().getDocument().addDocumentListener(
                new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                applyFilters();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                applyFilters();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                applyFilters();
            }
        });
    }

    private void applyFilters() {

        List<Product> filtered = new ArrayList<>();

        String search = view.getSearchField()
                .getText().trim().toLowerCase();

        if (search.equals("search for products,brands and more")) {
            search = "";
        }

        String category =
                (String) view.getCategoryComboBox().getSelectedItem();

        int maxPrice = view.getPriceSlider().getValue();

        for (Product p : allProducts) {

            if (!"Active".equalsIgnoreCase(p.getStatus())) {
                continue;
            }

            boolean matchesSearch =
                    (p.getProductName() != null
                    && p.getProductName().toLowerCase().contains(search))
                    || (p.getCategory() != null
                    && p.getCategory().toLowerCase().contains(search))
                    || (p.getDescription() != null
                    && p.getDescription().toLowerCase().contains(search));

            boolean matchesCategory =
                    category == null
                    || category.equals("All Categories")
                    || category.equals(p.getCategory());

            boolean matchesPrice = p.getPrice() <= maxPrice;

            if (matchesSearch && matchesCategory && matchesPrice) {
                filtered.add(p);
            }
        }

        String sort =
                (String) view.getSortComboBox().getSelectedItem();

        if ("Price: Low to High".equals(sort)) {
            filtered.sort(
                    Comparator.comparingDouble(Product::getPrice)
            );

        } else if ("Price: High to Low".equals(sort)) {
            filtered.sort(
                    Comparator.comparingDouble(Product::getPrice).reversed()
            );

        } else if ("Name: A-Z".equals(sort)) {
            filtered.sort(
                    Comparator.comparing(
                            Product::getProductName,
                            String.CASE_INSENSITIVE_ORDER
                    )
            );
        }

        displayProducts(filtered);
    }

    private void displayProducts(List<Product> products) {

        JPanel panel = view.getProductsPanel();
        panel.removeAll();

        if (products.isEmpty()) {
            JLabel empty = new JLabel("No products found.");
            empty.setFont(new Font("Segoe UI", Font.BOLD, 16));
            panel.add(empty);
        }

        for (Product product : products) {

            JPanel card = new JPanel();

            card.setLayout(
                    new BoxLayout(card, BoxLayout.Y_AXIS)
            );

            card.setPreferredSize(new Dimension(180, 250));
            card.setMinimumSize(new Dimension(180, 250));
            card.setBackground(Color.WHITE);

            card.setBorder(
                    BorderFactory.createLineBorder(Color.LIGHT_GRAY)
            );

            JLabel imageLabel = new JLabel();

            imageLabel.setPreferredSize(new Dimension(150, 110));
            imageLabel.setMaximumSize(new Dimension(150, 110));
            imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            imageLabel.setHorizontalAlignment(JLabel.CENTER);

            String path = product.getImagePath();

            if (path != null && !path.trim().isEmpty()) {

                File file = new File(path);

                if (file.exists()) {

                    ImageIcon original = new ImageIcon(path);

                    Image image = original.getImage().getScaledInstance(
                            150, 110, Image.SCALE_SMOOTH
                    );

                    imageLabel.setIcon(new ImageIcon(image));

                } else {
                    imageLabel.setText("Image unavailable");
                }

            } else {
                imageLabel.setText("No image");
            }

            JLabel name = new JLabel(product.getProductName());

            name.setFont(
                    new Font("Segoe UI", Font.BOLD, 14)
            );

            name.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel category = new JLabel(product.getCategory());

            category.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel price = new JLabel("Rs. " + product.getPrice());

            price.setForeground(new Color(0, 120, 50));

            price.setFont(
                    new Font("Segoe UI", Font.BOLD, 14)
            );

            price.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel stock = new JLabel(
                    product.getStock() > 0
                    ? "In Stock: " + product.getStock()
                    : "Out of Stock"
            );

            stock.setAlignmentX(Component.CENTER_ALIGNMENT);

            card.add(imageLabel);
            card.add(Box.createVerticalStrut(5));
            card.add(name);
            card.add(category);
            card.add(price);
            card.add(stock);

            // Make the complete product card clickable
            card.setCursor(new Cursor(Cursor.HAND_CURSOR));

            java.awt.event.MouseAdapter clickListener =
                    new java.awt.event.MouseAdapter() {

                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    openProductDetails(product);
                }
            };

            card.addMouseListener(clickListener);
            imageLabel.addMouseListener(clickListener);
            name.addMouseListener(clickListener);
            category.addMouseListener(clickListener);
            price.addMouseListener(clickListener);
            stock.addMouseListener(clickListener);

            panel.add(card);
        }

        panel.revalidate();
        panel.repaint();
    }

    // OPEN PRODUCT DETAILS
private void openProductDetails(Product product) {

    ProductDetails details = new ProductDetails();

    details.setProduct(product);

    details.setLocationRelativeTo(null);
    details.setVisible(true);

    view.dispose();
}
}
