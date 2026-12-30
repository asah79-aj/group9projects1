
package controller;

import dao.ProductDAO;
import model.Product;
import view.Dashboardforuser;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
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

        JPanel[] panels = {
            view.getPopularPanel1(),
            view.getPopularPanel2(),
            view.getPopularPanel3()
        };

        for (JPanel panel : panels) {
            panel.removeAll();
            panel.setLayout(new BorderLayout());
            panel.setBackground(Color.WHITE);
            panel.setBorder(new LineBorder(Color.LIGHT_GRAY));
        }

        if (products == null || products.isEmpty()) {

            panels[0].add(
                new JLabel("No popular products yet", JLabel.CENTER),
                BorderLayout.CENTER
            );

            for (JPanel panel : panels) {
                panel.revalidate();
                panel.repaint();
            }

            return;
        }

        int count = Math.min(products.size(), panels.length);

        for (int i = 0; i < count; i++) {

            Product product = products.get(i);

            JPanel card = createProductCard(product);

            panels[i].add(card, BorderLayout.CENTER);
        }

        for (JPanel panel : panels) {
            panel.revalidate();
            panel.repaint();
        }
    }

    private JPanel createProductCard(Product product) {

        JPanel card = new JPanel(new BorderLayout(5, 5));
        card.setBackground(Color.WHITE);

        JLabel imageLabel = new JLabel("", JLabel.CENTER);
        imageLabel.setPreferredSize(new Dimension(190, 100));

        String imagePath = product.getImagePath();

        if (imagePath != null && !imagePath.trim().isEmpty()) {

            File file = new File(imagePath);

            if (file.exists()) {

                ImageIcon original = new ImageIcon(file.getAbsolutePath());

                Image image = original.getImage().getScaledInstance(
                    110, 85, Image.SCALE_SMOOTH
                );

                imageLabel.setIcon(new ImageIcon(image));

            } else {
                imageLabel.setText("Image not found");
            }

        } else {
            imageLabel.setText("No image");
        }

        JLabel nameLabel = new JLabel(
            product.getProductName(), JLabel.CENTER
        );

        nameLabel.setFont(new Font("Arial", Font.BOLD, 12));

        JLabel priceLabel = new JLabel(
            "Rs. " + product.getPrice(), JLabel.CENTER
        );

        priceLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        JPanel detailsPanel = new JPanel(new GridLayout(2, 1));
        detailsPanel.setBackground(Color.WHITE);

        detailsPanel.add(nameLabel);
        detailsPanel.add(priceLabel);

        card.add(imageLabel, BorderLayout.CENTER);
        card.add(detailsPanel, BorderLayout.SOUTH);

        return card;
    }
}
