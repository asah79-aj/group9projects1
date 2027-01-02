
package controller;

import dao.ProductDAO;
import model.Product;
import view.Dashboardforuser;
import view.ProductDetails;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.List;

public class CustomerPopularProductsController {

    private final Dashboardforuser view;
    private final ProductDAO productDAO;

    public CustomerPopularProductsController(Dashboardforuser view) {

        this.view = view;
        this.productDAO = new ProductDAO();

        loadPopularProducts();
    }

    private void loadPopularProducts() {

        List<Product> products = productDAO.getPopularProducts();

        JPanel productPanel = view.getPopularPanel1();

        productPanel.removeAll();

        if (products == null || products.isEmpty()) {

            productPanel.setLayout(new BorderLayout());

            productPanel.add(
                    new JLabel("No popular products yet", JLabel.CENTER),
                    BorderLayout.CENTER
            );

            view.preparePopularProductsGrid(170);

            productPanel.revalidate();
            productPanel.repaint();

            return;
        }

        int rows = (int) Math.ceil(products.size() / 3.0);

        int cardHeight = 170;
        int gap = 15;

        int panelHeight = rows * cardHeight + (rows - 1) * gap;

        view.preparePopularProductsGrid(panelHeight);

        productPanel.setLayout(
                new GridLayout(rows, 3, gap, gap)
        );

        productPanel.setBackground(Color.WHITE);

        for (Product product : products) {

            JPanel card = createProductCard(product);

            productPanel.add(card);
        }

        productPanel.revalidate();
        productPanel.repaint();
    }

    private JPanel createProductCard(Product product) {

        JPanel card = new JPanel(new BorderLayout(5, 5));

        card.setBackground(Color.WHITE);

        card.setBorder(
                new LineBorder(Color.LIGHT_GRAY, 1, true)
        );

        JLabel imageLabel = new JLabel("", JLabel.CENTER);

        imageLabel.setPreferredSize(new Dimension(190, 110));

        String imagePath = product.getImagePath();

        if (imagePath != null && !imagePath.trim().isEmpty()) {

            File file = new File(imagePath);

            if (file.exists()) {

                ImageIcon original = new ImageIcon(file.getAbsolutePath());

                Image image = original.getImage().getScaledInstance(
                        120, 95, Image.SCALE_SMOOTH
                );

                imageLabel.setIcon(new ImageIcon(image));

            } else {

                imageLabel.setText("Image not found");
            }

        } else {

            imageLabel.setText("No image");
        }

        JLabel nameLabel = new JLabel(
                product.getProductName(),
                JLabel.CENTER
        );

        nameLabel.setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        JLabel priceLabel = new JLabel(
                "Rs. " + product.getPrice(),
                JLabel.CENTER
        );

        priceLabel.setFont(
                new Font("Arial", Font.PLAIN, 12)
        );

        JPanel detailsPanel = new JPanel(
                new GridLayout(2, 1)
        );

        detailsPanel.setBackground(Color.WHITE);

        detailsPanel.add(nameLabel);
        detailsPanel.add(priceLabel);

        card.add(imageLabel, BorderLayout.CENTER);
        card.add(detailsPanel, BorderLayout.SOUTH);

        // Open selected product details when clicked
        MouseAdapter clickListener = new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                openProductDetails(product);
            }
        };

        card.addMouseListener(clickListener);
        imageLabel.addMouseListener(clickListener);
        nameLabel.addMouseListener(clickListener);
        priceLabel.addMouseListener(clickListener);
        detailsPanel.addMouseListener(clickListener);

        card.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        return card;
    }

    private void openProductDetails(Product product) {

        ProductDetails detailsPage = new ProductDetails();

        detailsPage.setProduct(product);

        detailsPage.setLocationRelativeTo(null);
        detailsPage.setVisible(true);

        view.dispose();
    }
}
