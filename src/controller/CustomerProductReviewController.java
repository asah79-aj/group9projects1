
package controller;

import dao.ProductReviewDAO;
import model.ProductReviewModel;
import model.User;
import model.UserSession;
import view.ProductReviewsFrameforUSER;

import java.awt.Image;
import java.io.File;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class CustomerProductReviewController {

    private final ProductReviewsFrameforUSER view;
    private final ProductReviewDAO reviewDAO;

    private List<ProductReviewModel> deliveredProducts;
    private List<ProductReviewModel> customerReviews;

    private ProductReviewModel selectedExistingReview;

    public CustomerProductReviewController(ProductReviewsFrameforUSER view) {

        this.view = view;
        this.reviewDAO = new ProductReviewDAO();

        loadDeliveredProducts();

        view.getProductComboBox().addActionListener(e -> {
            displaySelectedProduct();
        });

        view.getRatingComboBox().addActionListener(e -> {
            displaySelectedRating();
        });

        view.getContinueButton().addActionListener(e -> {
            saveCustomerReview();
        });
    }

    // LOAD CUSTOMER'S DELIVERED PRODUCTS
    private void loadDeliveredProducts() {

        User user = UserSession.getCurrentUser();

        if (user == null) {
            JOptionPane.showMessageDialog(
                    view,
                    "Please log in first."
            );
            return;
        }

        deliveredProducts =
                reviewDAO.getDeliveredProducts(user.getId());

        customerReviews =
                reviewDAO.getCustomerReviews(user.getId());

        DefaultComboBoxModel<String> comboModel =
                new DefaultComboBoxModel<>();

        comboModel.addElement("Select a product");

        for (ProductReviewModel product : deliveredProducts) {
            comboModel.addElement(product.getProductName());
        }

        view.getProductComboBox().setModel(comboModel);

        if (deliveredProducts.isEmpty()) {

            view.getProductDetailsArea().setText(
                    "No delivered products available for review."
            );

            view.getProductImageLabel().setIcon(null);
            view.getProductImageLabel().setText("No Image");
        }
    }

    // DISPLAY SELECTED PRODUCT
    private void displaySelectedProduct() {

        int selectedIndex =
                view.getProductComboBox().getSelectedIndex();

        if (selectedIndex <= 0 || deliveredProducts == null) {

            selectedExistingReview = null;

            view.getProductDetailsArea().setText("");
            view.getProductImageLabel().setIcon(null);
            view.getProductImageLabel().setText("");

            view.getRatingComboBox().setSelectedIndex(0);
            view.getCommentArea().setText("");
            view.getRatingLabel().setText("Rating: Not selected");

            return;
        }

        ProductReviewModel product =
                deliveredProducts.get(selectedIndex - 1);

        String details =
                "Product Name: " + product.getProductName()
                + "\nCategory: " + product.getCategory()
                + "\nDescription: " + product.getDescription();

        view.getProductDetailsArea().setText(details);
        view.getProductDetailsArea().setEditable(false);

        displayProductImage(product.getProductImage());

        loadExistingReview(product);
    }

    // LOAD EXISTING REVIEW FOR SELECTED PRODUCT
    private void loadExistingReview(ProductReviewModel product) {

        selectedExistingReview = null;

        view.getRatingComboBox().setSelectedIndex(0);
        view.getCommentArea().setText("");
        view.getRatingLabel().setText("Rating: Not selected");

        if (customerReviews == null) {
            return;
        }

        for (ProductReviewModel review : customerReviews) {

            if (review.getOrderId() == product.getOrderId()
                    && review.getProductId() == product.getProductId()) {

                selectedExistingReview = review;

                view.getRatingComboBox().setSelectedIndex(
                        review.getRating()
                );

                view.getCommentArea().setText(
                        review.getComment()
                );

                view.getRatingLabel().setText(
                        "Rating: " + review.getRating() + " Stars"
                );

                break;
            }
        }
    }

    // DISPLAY PRODUCT IMAGE
    private void displayProductImage(String imagePath) {

        if (imagePath == null || imagePath.trim().isEmpty()) {

            view.getProductImageLabel().setIcon(null);
            view.getProductImageLabel().setText("No Image");

            return;
        }

        File imageFile = new File(imagePath);

        if (!imageFile.exists()) {

            view.getProductImageLabel().setIcon(null);
            view.getProductImageLabel().setText("Image not found");

            return;
        }

        ImageIcon originalIcon = new ImageIcon(imagePath);

        Image scaledImage = originalIcon.getImage().getScaledInstance(
                view.getProductImageLabel().getWidth(),
                view.getProductImageLabel().getHeight(),
                Image.SCALE_SMOOTH
        );

        view.getProductImageLabel().setText("");

        view.getProductImageLabel().setIcon(
                new ImageIcon(scaledImage)
        );
    }

    // DISPLAY SELECTED RATING
    private void displaySelectedRating() {

        String rating = (String)
                view.getRatingComboBox().getSelectedItem();

        if (rating == null || rating.equals("Select Stars")) {

            view.getRatingLabel().setText("Rating: Not selected");

        } else {

            view.getRatingLabel().setText("Rating: " + rating);
        }
    }

    // SAVE OR UPDATE CUSTOMER REVIEW
    private void saveCustomerReview() {

        int selectedIndex =
                view.getProductComboBox().getSelectedIndex();

        if (selectedIndex <= 0 || deliveredProducts == null) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please select a product."
            );

            return;
        }

        String selectedRating =
                (String) view.getRatingComboBox().getSelectedItem();

        if (selectedRating == null
                || selectedRating.equals("Select Stars")) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please select your star rating."
            );

            return;
        }

        String comment = view.getCommentArea().getText().trim();

        if (comment.isEmpty()) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please write your review comment."
            );

            return;
        }

        User user = UserSession.getCurrentUser();

        if (user == null) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please log in again."
            );

            return;
        }

        ProductReviewModel selectedProduct =
                deliveredProducts.get(selectedIndex - 1);

        int rating = Integer.parseInt(
                selectedRating.substring(0, 1)
        );

        ProductReviewModel review = new ProductReviewModel();

        review.setUserId(user.getId());
        review.setOrderId(selectedProduct.getOrderId());
        review.setProductId(selectedProduct.getProductId());
        review.setCustomerName(selectedProduct.getCustomerName());
        review.setProductName(selectedProduct.getProductName());
        review.setRating(rating);
        review.setComment(comment);

        boolean saved;

        if (selectedExistingReview != null) {

            review.setReviewId(
                    selectedExistingReview.getReviewId()
            );

            saved = reviewDAO.updateReview(review);

        } else {

            saved = reviewDAO.saveReview(review);
        }

        if (saved) {

            JOptionPane.showMessageDialog(
                    view,
                    selectedExistingReview != null
                            ? "Your review has been updated successfully!"
                            : "Your review has been submitted successfully!"
            );

            OrderDetailsNavigationController.goBack(view);

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    "Unable to save your review. Please try again.",
                    "Review Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
