
package model;

import dao.WishlistDAO;
import java.util.List;

public class WishlistModel {

    private final WishlistDAO wishlistDAO;

    public WishlistModel() {
        wishlistDAO = new WishlistDAO();
    }

    public boolean addProduct(int userId, int productId) {
        return wishlistDAO.addToWishlist(userId, productId);
    }

    public List<Product> getWishlist(int userId) {
        return wishlistDAO.getWishlistProducts(userId);
    }

    public boolean removeProduct(int userId, int productId) {
        return wishlistDAO.removeFromWishlist(userId, productId);
    }
}
