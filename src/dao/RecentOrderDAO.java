
package dao;

import database.DataConnection;
import model.RecentOrderModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class RecentOrderDAO {

    // Save a new customer order and return its database ID
    public int saveOrder(RecentOrderModel order) {

        String sql = "INSERT INTO orders "
                + "(user_id, customer_name, customer_email, "
                + "product_name, quantity, total_amount, "
                + "order_status, payment_method, delivery_address) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            pst.setInt(1, order.getUserId());
            pst.setString(2, order.getCustomerName());
            pst.setString(3, order.getCustomerEmail());
            pst.setString(4, order.getProductName());
            pst.setInt(5, order.getQuantity());
            pst.setDouble(6, order.getTotalAmount());
            pst.setString(7, "Order Placed");
            pst.setString(8, order.getPaymentMethod());
            pst.setString(9, order.getDeliveryAddress());

            int affectedRows = pst.executeUpdate();

            if (affectedRows > 0) {

                try (ResultSet keys = pst.getGeneratedKeys()) {

                    if (keys.next()) {
                        return keys.getInt(1);
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }

    // Get all customer orders for the admin
    public List<RecentOrderModel> getAllOrders() {

        List<RecentOrderModel> orders = new ArrayList<>();

        String sql = "SELECT * FROM orders ORDER BY order_date DESC";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                RecentOrderModel order = new RecentOrderModel();

                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setCustomerName(rs.getString("customer_name"));
                order.setCustomerEmail(rs.getString("customer_email"));
                order.setProductName(rs.getString("product_name"));
                order.setQuantity(rs.getInt("quantity"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setOrderStatus(rs.getString("order_status"));
                order.setOrderDate(rs.getTimestamp("order_date"));
                order.setPaymentMethod(rs.getString("payment_method"));
                order.setDeliveryAddress(rs.getString("delivery_address"));
                order.setEstimatedDeliveryDate(
                        rs.getDate("estimated_delivery_date"));

                orders.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orders;
    }

    // Update order status
    public boolean updateOrderStatus(int orderId, String status) {

        String sql = "UPDATE orders SET order_status = ? WHERE order_id = ?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, status);
            pst.setInt(2, orderId);

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Update estimated delivery date selected by admin
    public boolean updateEstimatedDeliveryDate(
            int orderId,
            java.sql.Date deliveryDate) {

        String sql = "UPDATE orders "
                + "SET estimated_delivery_date = ? "
                + "WHERE order_id = ?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setDate(1, deliveryDate);
            pst.setInt(2, orderId);

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    
public List<RecentOrderModel> getOrdersByUserId(int userId) {

    List<RecentOrderModel> orders = new ArrayList<>();

    String sql = "SELECT * FROM orders WHERE user_id = ? "
            + "ORDER BY order_date DESC";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setInt(1, userId);

        try (ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                RecentOrderModel order = new RecentOrderModel();

                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setCustomerName(rs.getString("customer_name"));
                order.setCustomerEmail(rs.getString("customer_email"));
                order.setProductName(rs.getString("product_name"));
                order.setQuantity(rs.getInt("quantity"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setOrderStatus(rs.getString("order_status"));
                order.setOrderDate(rs.getTimestamp("order_date"));
                order.setPaymentMethod(rs.getString("payment_method"));
                order.setDeliveryAddress(rs.getString("delivery_address"));
                order.setEstimatedDeliveryDate(
                        rs.getDate("estimated_delivery_date"));

                orders.add(order);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return orders;
}

}
