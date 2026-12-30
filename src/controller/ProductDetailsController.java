
package controller;

import model.Product;
import model.WishlistModel;
import model.UserSession;
import model.CartModel;

import view.ProductDetails;
import view.Whislistforuserframe;
import view.Shoppingcartforuser;
import view.CheckoutForUSER;

import javax.swing.JOptionPane;

public class ProductDetailsController {

    private final ProductDetails view;
    private final WishlistModel wishlistModel;
    private final CartModel cartModel;

    private Product selectedProduct;
    private String selectedColour = "";
    private int quantity = 1;

    public ProductDetailsController(ProductDetails view) {

        this.view = view;
        this.wishlistModel = new WishlistModel();
        this.cartModel = new CartModel();

        view.getBlackButton().addActionListener(e -> selectBlack());
        view.getWhiteButton().addActionListener(e -> selectWhite());

        view.getPlusButton().addActionListener(e -> increaseQuantity());
        view.getMinusButton().addActionListener(e -> decreaseQuantity());

        view.getWishlistButton().addActionListener(e -> addToWishlist());
        view.getAddCartButton().addActionListener(e -> addToCart());
        view.getBuyNowButton().addActionListener(e -> buyNow());
    }

    public void setProduct(Product product) {
        selectedProduct = product;
        quantity = 1;
        selectedColour = "";
        view.updateQuantity(quantity);
    }

    private void selectBlack() {
        selectedColour = "Black";
        view.setSelectedColour("Black");
    }

    private void selectWhite() {
        selectedColour = "White";
        view.setSelectedColour("White");
    }

    private void increaseQuantity() {

        if (selectedProduct == null) {
            return;
        }

        if (quantity < selectedProduct.getStock()) {
            quantity++;
            view.updateQuantity(quantity);
        } else {
            JOptionPane.showMessageDialog(
                    view,
                    "You cannot select more than available stock."
            );
        }
    }

    private void decreaseQuantity() {

        if (quantity > 1) {
            quantity--;
            view.updateQuantity(quantity);
        }
    }

    private boolean validateSelection() {

        if (selectedProduct == null) {
            JOptionPane.showMessageDialog(view,
                    "Product not selected.");
            return false;
        }

        if (selectedColour.isEmpty()) {
            JOptionPane.showMessageDialog(view,
                    "Please select a colour.");
            return false;
        }

        if (quantity < 1 || quantity > selectedProduct.getStock()) {
            JOptionPane.showMessageDialog(view,
                    "Invalid quantity.");
            return false;
        }

        return true;
    }

    // Add product to wishlist
    private void addToWishlist() {

        if (!validateSelection()) {
            return;
        }

        if (UserSession.getCurrentUser() == null) {
            JOptionPane.showMessageDialog(view,
                    "Please login first.");
            return;
        }

        int userId = UserSession.getCurrentUser().getId();
        int productId = selectedProduct.getId();

        boolean saved = wishlistModel.addProduct(userId, productId);

        if (saved) {

            JOptionPane.showMessageDialog(view,
                    "Product added to your Wishlist successfully!");

            Whislistforuserframe wishlistPage =
                    new Whislistforuserframe();

            wishlistPage.setLocationRelativeTo(null);
            wishlistPage.setVisible(true);

            view.dispose();

        } else {

            JOptionPane.showMessageDialog(view,
                    "This product may already be in your Wishlist "
                    + "or could not be saved.",
                    "Wishlist",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    // Add product to cart
    private boolean saveProductToCart() {

        if (UserSession.getCurrentUser() == null) {
            JOptionPane.showMessageDialog(view,
                    "Please login first.");
            return false;
        }

        int userId = UserSession.getCurrentUser().getId();

        return cartModel.addProduct(
                userId,
                selectedProduct.getId(),
                selectedColour,
                quantity
        );
    }

    private void addToCart() {

        if (!validateSelection()) {
            return;
        }

        boolean added = saveProductToCart();

        if (added) {

            JOptionPane.showMessageDialog(view,
                    "Product added to your cart successfully!");

            view.dispose();

            Shoppingcartforuser cartPage =
                    new Shoppingcartforuser();

            cartPage.setLocationRelativeTo(null);
            cartPage.setVisible(true);

        } else {

            JOptionPane.showMessageDialog(view,
                    "Unable to add product to cart. Please try again.",
                    "Cart Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
private void buyNow() {

    if (!validateSelection()) {
        return;
    }

    if (UserSession.getCurrentUser() == null) {
        JOptionPane.showMessageDialog(view, "Please login first.");
        return;
    }

    CheckoutForUSER checkoutPage = new CheckoutForUSER(
            view,
            selectedProduct,
            selectedColour,
            quantity
    );

    checkoutPage.setLocationRelativeTo(null);
    checkoutPage.setVisible(true);
    view.setVisible(false);
}
    
}
