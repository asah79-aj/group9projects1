
package controller;

import dao.ProductReviewDAO;
import model.ProductReviewModel;
import view.SettingsAdmin;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;
import java.io.File;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.Box;
import javax.swing.BoxLayout;

public class AdminProductReviewController {

    private final SettingsAdmin view;
    private final ProductReviewDAO reviewDAO;

    private JPanel reviewsPanel;
    private JLabel heading;
    private JLabel countLabel;

    public AdminProductReviewController(SettingsAdmin view) {
        this.view = view;
        this.reviewDAO = new ProductReviewDAO();
    }

    // OPEN ADMIN REVIEWS POPUP
    public void showReviews() {

        JDialog dialog = new JDialog(
                view,
                "NexaCart - Customer Reviews",
                true
        );

        dialog.setSize(700, 650);
        dialog.setLocationRelativeTo(view);
        dialog.setLayout(new BorderLayout(10, 10));

        heading = new JLabel(
                "Customer Product Reviews",
                JLabel.CENTER
        );

        heading.setFont(
                new java.awt.Font("Arial", java.awt.Font.BOLD, 20)
        );

        heading.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 5, 10)
        );

        countLabel = new JLabel("Loading reviews...", JLabel.CENTER);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(heading, BorderLayout.NORTH);
        topPanel.add(countLabel, BorderLayout.SOUTH);

        dialog.add(topPanel, BorderLayout.NORTH);

        reviewsPanel = new JPanel();

        reviewsPanel.setLayout(
                new BoxLayout(reviewsPanel, BoxLayout.Y_AXIS)
        );

        reviewsPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        JScrollPane scrollPane = new JScrollPane(reviewsPanel);

        dialog.add(scrollPane, BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh");
        JButton closeButton = new JButton("Close");

        refreshButton.addActionListener(e -> loadReviews());

        closeButton.addActionListener(e -> dialog.dispose());

        JPanel bottomPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        bottomPanel.add(refreshButton);
        bottomPanel.add(closeButton);

        dialog.add(bottomPanel, BorderLayout.SOUTH);

        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        // LOAD LATEST REVIEWS WHEN POPUP OPENS
        loadReviews();

        dialog.setVisible(true);
    }

    // LOAD LATEST REVIEWS FROM DATABASE
    private void loadReviews() {

        reviewsPanel.removeAll();

        List<ProductReviewModel> reviews =
                reviewDAO.getAllReviews();

        countLabel.setText(
                "Total Customer Reviews: " + reviews.size()
        );

        if (reviews.isEmpty()) {

            JLabel emptyLabel = new JLabel(
                    "No customer reviews submitted yet."
            );

            emptyLabel.setAlignmentX(JLabel.CENTER_ALIGNMENT);

            reviewsPanel.add(emptyLabel);

        } else {

            for (ProductReviewModel review : reviews) {

                JPanel card = new JPanel(
                        new BorderLayout(10, 10)
                );

                card.setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(
                                        java.awt.Color.LIGHT_GRAY
                                ),
                                BorderFactory.createEmptyBorder(
                                        12, 12, 12, 12
                                )
                        )
                );

                card.setMaximumSize(
                        new Dimension(Integer.MAX_VALUE, 220)
                );

                // PRODUCT IMAGE
                JLabel imageLabel = new JLabel("No Image");

                imageLabel.setPreferredSize(
                        new Dimension(120, 140)
                );

                String imagePath = review.getProductImage();

                if (imagePath != null
                        && !imagePath.trim().isEmpty()
                        && new File(imagePath).exists()) {

                    ImageIcon icon = new ImageIcon(imagePath);

                    Image scaled = icon.getImage().getScaledInstance(
                            110, 130, Image.SCALE_SMOOTH
                    );

                    imageLabel.setText("");

                    imageLabel.setIcon(new ImageIcon(scaled));
                }

                card.add(imageLabel, BorderLayout.WEST);

                // REVIEW DETAILS
                JTextArea details = new JTextArea();

                details.setEditable(false);
                details.setLineWrap(true);
                details.setWrapStyleWord(true);

                details.setText(
                        "Customer: " + review.getCustomerName()
                        + "\nProduct: " + review.getProductName()
                        + "\nCategory: " + review.getCategory()
                        + "\nDescription: " + review.getDescription()
                        + "\nRating: " + "★".repeat(
                                Math.max(0, Math.min(5, review.getRating()))
                        )
                        + " (" + review.getRating() + "/5)"
                        + "\nComment: " + review.getComment()
                        + "\nReview Date: " + review.getReviewDate()
                );

                details.setFont(
                        new java.awt.Font(
                                "Arial",
                                java.awt.Font.PLAIN,
                                13
                        )
                );

                card.add(
                        new JScrollPane(details),
                        BorderLayout.CENTER
                );

                reviewsPanel.add(card);

                reviewsPanel.add(
                        Box.createVerticalStrut(12)
                );
            }
        }

        reviewsPanel.revalidate();
        reviewsPanel.repaint();
    }
}
