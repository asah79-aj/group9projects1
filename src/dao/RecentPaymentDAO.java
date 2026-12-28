package dao;

import database.DataConnection;
import model.RecentPaymentModel;
import java.sql.*;

public class RecentPaymentDAO {

    public RecentPaymentModel getLatestPayment() throws SQLException {

        String sql = "SELECT payment_id, order_id, customer_name, "
                + "payment_method, transaction_id, payment_status, "
                + "amount, payment_date FROM payments "
                + "ORDER BY payment_date DESC, payment_id DESC LIMIT 1";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            if (rs.next()) {
                return new RecentPaymentModel(
                        rs.getInt("payment_id"),
                        rs.getInt("order_id"),
                        rs.getString("customer_name"),
                        rs.getString("payment_method"),
                        rs.getString("transaction_id"),
                        rs.getString("payment_status"),
                        rs.getBigDecimal("amount"),
                        rs.getTimestamp("payment_date")
                );
            }
        }

        return null;
    }
}