
package dao;

import database.DataConnection;
import model.RecentOrderModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RecentOrderDAO {

    public RecentOrderModel getLatestOrder() throws SQLException {

        String sql =
            "SELECT order_id, user_id, customer_name, " +
            "customer_email, product_name, quantity, " +
            "total_amount, order_status, order_date " +
            "FROM orders " +
            "ORDER BY order_date DESC, order_id DESC LIMIT 1";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            if (rs.next()) {

                return new RecentOrderModel(
                    rs.getInt("order_id"),
                    rs.getInt("user_id"),
                    rs.getString("customer_name"),
                    rs.getString("customer_email"),
                    rs.getString("product_name"),
                    rs.getInt("quantity"),
                    rs.getBigDecimal("total_amount"),
                    rs.getString("order_status"),
                    rs.getTimestamp("order_date")
                );
            }
        }

        return null;
    }
}
