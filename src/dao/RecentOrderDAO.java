
package dao;

import database.DataConnection;
import model.RecentOrderModel;
import model.CartItem;
import model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class RecentOrderDAO {

    // SAVE A NEW CUSTOMER ORDER
    public int saveOrder(RecentOrderModel order) {

        String sql = "INSERT INTO orders "
                + "(user_id, customer_name, customer_email, "
                + "product_name, quantity, total_amount, "
                + "order_status, payment_method, delivery_address, "
                + "promo_code, discount_amount) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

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
            pst.setString(10, order.getPromoCode());
            pst.setDouble(11, order.getDiscountAmount());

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

    // GET ALL CUSTOMER ORDERS FOR ADMIN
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

                order.setPromoCode(rs.getString("promo_code"));
                order.setDiscountAmount(
                        rs.getDouble("discount_amount"));

                orders.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orders;
    }

    // SAVE ORDER, ORDER ITEMS AND PAYMENT TOGETHER
    public int saveOrderWithItems(
            RecentOrderModel order,
            List<CartItem> items) {

        String orderSQL = "INSERT INTO orders "
                + "(user_id, customer_name, customer_email, "
                + "product_name, quantity, total_amount, "
                + "order_status, payment_method, delivery_address, "
                + "promo_code, discount_amount) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        String itemSQL = "INSERT INTO order_items "
                + "(order_id, product_id, product_name, "
                + "selected_colour, quantity, unit_price, subtotal) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        String paymentSQL = "INSERT INTO payments "
                + "(order_id, customer_name, payment_method, "
                + "transaction_id, payment_status, amount) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DataConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                int orderId;

                // 1. SAVE MAIN ORDER
                try (PreparedStatement pst = con.prepareStatement(
                        orderSQL, Statement.RETURN_GENERATED_KEYS)) {

                    pst.setInt(1, order.getUserId());
                    pst.setString(2, order.getCustomerName());
                    pst.setString(3, order.getCustomerEmail());
                    pst.setString(4, order.getProductName());
                    pst.setInt(5, order.getQuantity());
                    pst.setDouble(6, order.getTotalAmount());
                    pst.setString(7, "Order Placed");
                    pst.setString(8, order.getPaymentMethod());
                    pst.setString(9, order.getDeliveryAddress());
                    pst.setString(10, order.getPromoCode());
                    pst.setDouble(11, order.getDiscountAmount());

                    pst.executeUpdate();

                    try (ResultSet keys = pst.getGeneratedKeys()) {

                        if (!keys.next()) {
                            throw new Exception(
                                    "Order ID was not generated.");
                        }

                        orderId = keys.getInt(1);
                    }
                }

                // 2. SAVE EACH PRODUCT SEPARATELY
                try (PreparedStatement pst =
                        con.prepareStatement(itemSQL)) {

                    for (CartItem item : items) {

                        Product product = item.getProduct();

                        if (product == null) {
                            throw new Exception(
                                    "Product information missing.");
                        }

                        double price = product.getPrice();
                        int quantity = item.getQuantity();

                        pst.setInt(1, orderId);
                        pst.setInt(2, product.getId());
                        pst.setString(3, product.getProductName());
                        pst.setString(4, item.getSelectedColour());
                        pst.setInt(5, quantity);
                        pst.setDouble(6, price);
                        pst.setDouble(7, price * quantity);

                        pst.executeUpdate();
                    }
                }

                // 3. SAVE PAYMENT INFORMATION
                try (PreparedStatement pst =
                        con.prepareStatement(paymentSQL)) {

                    pst.setInt(1, orderId);
                    pst.setString(2, order.getCustomerName());
                    pst.setString(3, order.getPaymentMethod());
                    pst.setNull(4, java.sql.Types.VARCHAR);
                    pst.setString(5, "Pending");
                    pst.setDouble(6, order.getTotalAmount());

                    pst.executeUpdate();
                }

                // 4. COMMIT ALL RECORDS
                con.commit();

                return orderId;

            } catch (Exception e) {

                con.rollback();
                e.printStackTrace();

                return -1;

            } finally {

                con.setAutoCommit(true);
            }

        } catch (Exception e) {

            e.printStackTrace();
            return -1;
        }
    }

    // UPDATE ORDER STATUS
    public boolean updateOrderStatus(int orderId, String status) {

        String sql = "UPDATE orders SET order_status = ? "
                + "WHERE order_id = ?";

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

    // UPDATE ESTIMATED DELIVERY DATE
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

    // GET ORDERS BY CUSTOMER ID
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

                    order.setPromoCode(rs.getString("promo_code"));
                    order.setDiscountAmount(
                            rs.getDouble("discount_amount"));

                    orders.add(order);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orders;
    }
}
