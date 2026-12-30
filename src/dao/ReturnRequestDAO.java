
package dao;

import database.DataConnection;
import model.ReturnRequest;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ReturnRequestDAO {

    // SAVE CUSTOMER RETURN REQUEST
    public boolean saveRequest(ReturnRequest request) {

        String checkSQL =
                "SELECT request_id FROM return_requests "
                + "WHERE order_item_id = ?";

        String insertSQL =
                "INSERT INTO return_requests "
                + "(order_id, order_item_id, user_id, customer_name, "
                + "customer_email, product_name, product_quantity, "
                + "product_price, return_reason, problem_description, "
                + "request_status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 'Pending')";

        try (Connection con = DataConnection.getConnection()) {

            // CHECK DUPLICATE REQUEST
            try (PreparedStatement check =
                    con.prepareStatement(checkSQL)) {

                check.setInt(1, request.getOrderItemId());

                try (ResultSet rs = check.executeQuery()) {

                    if (rs.next()) {
                        return false;
                    }
                }
            }

            // SAVE NEW REQUEST
            try (PreparedStatement pst =
                    con.prepareStatement(insertSQL)) {

                pst.setInt(1, request.getOrderId());
                pst.setInt(2, request.getOrderItemId());
                pst.setInt(3, request.getUserId());
                pst.setString(4, request.getCustomerName());
                pst.setString(5, request.getCustomerEmail());
                pst.setString(6, request.getProductName());
                pst.setInt(7, request.getProductQuantity());
                pst.setDouble(8, request.getProductPrice());
                pst.setString(9, request.getReturnReason());
                pst.setString(10, request.getProblemDescription());

                return pst.executeUpdate() > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // GET RETURN REQUESTS FOR ONE CUSTOMER
    public List<ReturnRequest> getRequestsByUserId(int userId) {

        List<ReturnRequest> requests = new ArrayList<>();

        String sql = "SELECT * FROM return_requests "
                + "WHERE user_id = ? ORDER BY request_date DESC";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, userId);

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {
                    requests.add(mapRequest(rs));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return requests;
    }

    // GET ALL CUSTOMER REQUESTS FOR ADMIN
    public List<ReturnRequest> getAllRequests() {

        List<ReturnRequest> requests = new ArrayList<>();

        String sql = "SELECT * FROM return_requests "
                + "ORDER BY request_date DESC";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                requests.add(mapRequest(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return requests;
    }

    // UPDATE ADMIN DECISION
    public boolean updateRequestStatus(
            int requestId,
            String status,
            String adminRemark) {

        String sql = "UPDATE return_requests "
                + "SET request_status = ?, admin_remark = ? "
                + "WHERE request_id = ?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, status);
            pst.setString(2, adminRemark);
            pst.setInt(3, requestId);

            return pst.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // MAP DATABASE DATA TO MODEL
    private ReturnRequest mapRequest(ResultSet rs)
            throws java.sql.SQLException {

        ReturnRequest request = new ReturnRequest();

        request.setRequestId(rs.getInt("request_id"));
        request.setOrderId(rs.getInt("order_id"));
        request.setOrderItemId(rs.getInt("order_item_id"));
        request.setUserId(rs.getInt("user_id"));

        request.setCustomerName(rs.getString("customer_name"));
        request.setCustomerEmail(rs.getString("customer_email"));

        request.setProductName(rs.getString("product_name"));
        request.setProductQuantity(rs.getInt("product_quantity"));
        request.setProductPrice(rs.getDouble("product_price"));

        request.setReturnReason(rs.getString("return_reason"));
        request.setProblemDescription(
                rs.getString("problem_description"));

        request.setRequestStatus(rs.getString("request_status"));
        request.setAdminRemark(rs.getString("admin_remark"));
        request.setRequestDate(rs.getTimestamp("request_date"));

        return request;
    }
}
