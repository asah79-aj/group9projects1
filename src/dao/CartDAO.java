
package dao;

import database.DataConnection;
import model.CartItem;
import model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CartDAO {

    public boolean addToCart(int userId, int productId,
            String colour, int quantity) {

        String sql = "INSERT INTO cart "
                + "(user_id, product_id, selected_colour, quantity) "
                + "VALUES (?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE "
                + "quantity = quantity + VALUES(quantity)";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, userId);
            pst.setInt(2, productId);
            pst.setString(3, colour);
            pst.setInt(4, quantity);

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<CartItem> getCartItems(int userId) {

        List<CartItem> items = new ArrayList<>();

        String sql = "SELECT c.id AS cart_id, c.user_id, "
                + "c.selected_colour, c.quantity, "
                + "p.id AS product_id, p.product_name, "
                + "p.description, p.category, p.price, "
                + "p.image_path, p.stock, p.status "
                + "FROM cart c "
                + "JOIN products p ON c.product_id = p.id "
                + "WHERE c.user_id = ?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, userId);

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {

                    Product product = new Product();
                    product.setId(rs.getInt("product_id"));
                    product.setProductName(rs.getString("product_name"));
                    product.setDescription(rs.getString("description"));
                    product.setCategory(rs.getString("category"));
                    product.setPrice(rs.getDouble("price"));
                    product.setImagePath(rs.getString("image_path"));
                    product.setStock(rs.getInt("stock"));
                    product.setStatus(rs.getString("status"));

                    CartItem item = new CartItem(
                            rs.getInt("cart_id"),
                            rs.getInt("user_id"),
                            product,
                            rs.getString("selected_colour"),
                            rs.getInt("quantity")
                    );

                    items.add(item);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return items;
    }

    public boolean removeFromCart(int userId, int cartId) {

        String sql = "DELETE FROM cart WHERE user_id = ? AND id = ?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, userId);
            pst.setInt(2, cartId);

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateQuantity(int userId, int cartId, int quantity) {

        String sql = "UPDATE cart c "
                + "JOIN products p ON c.product_id = p.id "
                + "SET c.quantity = ? "
                + "WHERE c.user_id = ? AND c.id = ? "
                + "AND ? >= 1 AND ? <= p.stock";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, quantity);
            pst.setInt(2, userId);
            pst.setInt(3, cartId);
            pst.setInt(4, quantity);
            pst.setInt(5, quantity);

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
