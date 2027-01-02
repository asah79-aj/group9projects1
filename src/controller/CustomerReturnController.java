
package controller;
import java.text.SimpleDateFormat;

import dao.OrderItemDAO;
import dao.ReturnRequestDAO;

import model.OrderItem;
import model.ReturnRequest;
import model.User;
import model.UserSession;

import view.ReturnandRefundsforuser;

import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CustomerReturnController {

    private final ReturnandRefundsforuser view;

    private final OrderItemDAO orderItemDAO;
    private final ReturnRequestDAO returnRequestDAO;

    private final List<OrderItem> displayedItems =
            new ArrayList<>();

    public CustomerReturnController(ReturnandRefundsforuser view) {

        this.view = view;

        orderItemDAO = new OrderItemDAO();
        returnRequestDAO = new ReturnRequestDAO();

        loadReceivedProducts();
        loadMyReturnRequests();

        view.getReturnTable().addMouseListener(
                new java.awt.event.MouseAdapter() {

            @Override
            public void mouseClicked(
                    java.awt.event.MouseEvent evt) {

                if (evt.getClickCount() == 2) {
                    submitReturnRequest();
                }
            }
        });
    }

    // LOAD RECEIVED PRODUCTS
    private void loadReceivedProducts() {

        User user = UserSession.getCurrentUser();

        if (user == null) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please log in first.");

            return;
        }

        DefaultTableModel model =
                new DefaultTableModel(
                        new String[]{
                            "S.N",
                            "Order ID",
                            "Product",
                            "Colour",
                            "Quantity",
                            "Price",
                            "Action"
                        }, 0) {

            @Override
            public boolean isCellEditable(
                    int row, int column) {
                return false;
            }
        };

        displayedItems.clear();

        try {

            List<OrderItem> items =
                    orderItemDAO.getReceivedItemsByUserId(
                            user.getId());

            List<ReturnRequest> existingRequests =
                    returnRequestDAO.getRequestsByUserId(
                            user.getId());

            Set<Integer> requestedItemIds = new HashSet<>();

            for (ReturnRequest request : existingRequests) {
                requestedItemIds.add(
                        request.getOrderItemId());
            }

            int serial = 1;

            for (OrderItem item : items) {

                // SKIP PRODUCTS WITH EXISTING REQUESTS
                if (requestedItemIds.contains(item.getItemId())) {
                    continue;
                }

                displayedItems.add(item);

                model.addRow(new Object[]{
                    serial++,
                    item.getOrderId(),
                    item.getProductName(),
                    item.getSelectedColour(),
                    item.getQuantity(),
                    String.format(
                            "Rs. %.2f",
                            item.getUnitPrice()),
                    "Double-click to return"
                });
            }

            JTable table = view.getReturnTable();

            table.setModel(model);

            if (displayedItems.isEmpty()) {

                JOptionPane.showMessageDialog(
                        view,
                        "No eligible products available for return.\n"
                        + "Only received orders without an existing "
                        + "return request are displayed.");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    view,
                    "Unable to load return products: "
                    + e.getMessage());

            e.printStackTrace();
        }
    }

    // SUBMIT RETURN REQUEST
    private void submitReturnRequest() {

        JTable table = view.getReturnTable();

        int selectedRow = table.getSelectedRow();

        if (selectedRow < 0
                || selectedRow >= displayedItems.size()) {
            return;
        }

        OrderItem item = displayedItems.get(selectedRow);

        User user = UserSession.getCurrentUser();

        if (user == null) {
            JOptionPane.showMessageDialog(
                    view,
                    "Please log in again.");
            return;
        }

        String[] reasons = {
            "Damaged product",
            "Wrong product received",
            "Product not as described",
            "Missing parts",
            "Other"
        };

        String reason = (String) JOptionPane.showInputDialog(
                view,
                "Select your return reason:",
                "Return Reason",
                JOptionPane.QUESTION_MESSAGE,
                null,
                reasons,
                reasons[0]);

        if (reason == null) {
            return;
        }

        String description = JOptionPane.showInputDialog(
                view,
                "Describe the problem with the product:",
                "Problem Description",
                JOptionPane.QUESTION_MESSAGE);

        if (description == null) {
            return;
        }

        if (description.trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please describe the problem.");

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Confirm your return request?\n\n"
                + "Product: " + item.getProductName()
                + "\nColour: " + item.getSelectedColour()
                + "\nQuantity: " + item.getQuantity()
                + "\nPrice: Rs. "
                + String.format("%.2f", item.getUnitPrice()),
                "Confirm Return",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        ReturnRequest request = new ReturnRequest();

        request.setOrderId(item.getOrderId());
        request.setOrderItemId(item.getItemId());
        request.setUserId(user.getId());

        request.setCustomerName(user.getFullName());
        request.setCustomerEmail(user.getEmail());

        request.setProductName(item.getProductName());
        request.setProductQuantity(item.getQuantity());
        request.setProductPrice(item.getUnitPrice());

        request.setReturnReason(reason);
        request.setProblemDescription(description.trim());

        boolean saved = returnRequestDAO.saveRequest(request);

        if (saved) {

            JOptionPane.showMessageDialog(
                    view,
                    "Return request submitted successfully!\n"
                    + "Your request status is Pending.");

            loadReceivedProducts();

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    "Unable to submit return request.\n"
                    + "This product may already have a request.");
        }
    }
    // LOAD CUSTOMER'S PREVIOUS RETURN REQUESTS
private void loadMyReturnRequests() {

    User user = UserSession.getCurrentUser();

    if (user == null) {
        return;
    }

    DefaultTableModel model =
            new DefaultTableModel(
                    new String[]{
                        "S.N",
                        "Order ID",
                        "Product",
                        "Reason",
                        "Description",
                        "Request Date",
                        "Status",
                        "Admin Remark"
                    }, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    try {

        List<ReturnRequest> requests =
                returnRequestDAO.getRequestsByUserId(user.getId());

        SimpleDateFormat dateFormat =
                new SimpleDateFormat("yyyy-MM-dd HH:mm");

        int serial = 1;

        for (ReturnRequest request : requests) {

            String requestDate = "";

            if (request.getRequestDate() != null) {
                requestDate =
                        dateFormat.format(request.getRequestDate());
            }

            String remark = request.getAdminRemark();

            if (remark == null || remark.trim().isEmpty()) {
                remark = "No admin remark yet";
            }

            model.addRow(new Object[]{
                serial++,
                request.getOrderId(),
                request.getProductName(),
                request.getReturnReason(),
                request.getProblemDescription(),
                requestDate,
                request.getRequestStatus(),
                remark
            });
        }

        view.getMyRequestsTable().setModel(model);

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                view,
                "Unable to load your return requests: "
                + e.getMessage());

        e.printStackTrace();
    }
}
}
