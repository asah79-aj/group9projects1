
package dao;

import database.DataConnection;
import model.OrderItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class OrderItemDAO {

    // GET RETURN-ELIGIBLE ITEMS FOR A CUSTOMER
    public List<OrderItem> getReceivedItemsByUserId(int userId) {

        List<OrderItem> items = new ArrayList<>();

        String sql =
                "SELECT oi.item_id, oi.order_id, o.user_id, "
                + "oi.product_id, oi.product_name, "
                + "oi.selected_colour, oi.quantity, "
                + "oi.unit_price, oi.subtotal "
                + "FROM order_items oi "
                + "JOIN orders o ON oi.order_id = o.order_id "
                + "WHERE o.user_id = ? "
                + "AND LOWER(TRIM(o.order_status)) = 'received' "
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
                    item.setSelectedColour(
                            rs.getString("selected_colour"));
                    item.setQuantity(rs.getInt("quantity"));
                    item.setUnitPrice(rs.getDouble("unit_price"));
                    item.setSubtotal(rs.getDouble("subtotal"));

                    items.add(item);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return items;
    }
}
