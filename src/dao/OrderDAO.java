package dao;

import database.DataConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.OrderItem;

public class OrderDAO {

    // GET TOTAL ORDERS COUNT
    public int getTotalOrders() {

        String sql = "SELECT COUNT(*) FROM orders";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
    // GET DELIVERED PRODUCTS FOR A CUSTOMER TO REVIEW
public List<OrderItem> getDeliveredProductsForReview(int userId) {

    List<OrderItem> items = new ArrayList<>();

    String sql = "SELECT oi.item_id, oi.order_id, o.user_id, "
            + "oi.product_id, oi.product_name, oi.selected_colour, "
            + "oi.quantity, oi.unit_price, oi.subtotal "
            + "FROM order_items oi "
            + "INNER JOIN orders o ON oi.order_id = o.order_id "
            + "WHERE o.user_id = ? "
            + "AND o.order_status = 'Delivered' "
            + "ORDER BY o.order_date DESC";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setInt(1, userId);

        try (ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                OrderItem item = new OrderItem();

                item.setItemId(rs.getInt("item_id"));
                item.setOrderId(rs.getInt("order_id"));
                item.setUserId(rs.getInt("user_id"));
                item.setProductId(rs.getInt("product_id"));
                item.setProductName(rs.getString("product_name"));
                item.setSelectedColour(rs.getString("selected_colour"));
                item.setQuantity(rs.getInt("quantity"));
                item.setUnitPrice(rs.getDouble("unit_price"));
                item.setSubtotal(rs.getDouble("subtotal"));

                items.add(item);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return items;
}
}