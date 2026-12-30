
package model;

import dao.CartDAO;
import java.util.List;

public class CartModel {

    private final CartDAO cartDAO;

    public CartModel() {
        cartDAO = new CartDAO();
    }

    public boolean addProduct(int userId, int productId,
            String colour, int quantity) {

        return cartDAO.addToCart(
                userId, productId, colour, quantity);
    }

    public List<CartItem> getCartItems(int userId) {
        return cartDAO.getCartItems(userId);
    }

    public boolean removeProduct(int userId, int cartId) {
        return cartDAO.removeFromCart(userId, cartId);
    }

    public boolean updateQuantity(int userId, int cartId,
            int quantity) {

        return cartDAO.updateQuantity(
                userId, cartId, quantity);
    }
}
