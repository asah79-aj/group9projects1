
package controller;

import dao.ReturnRequestDAO;
import model.ReturnRequest;
import view.ReturnAdmin;

import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import java.util.List;

public class AdminReturnController {

    private final ReturnAdmin view;
    private final ReturnRequestDAO returnDAO;

    private List<ReturnRequest> requests;

    public AdminReturnController(ReturnAdmin view) {

        this.view = view;
        this.returnDAO = new ReturnRequestDAO();

        loadReturnRequests();

        view.getReturnTable().addMouseListener(
                new java.awt.event.MouseAdapter() {

            @Override
            public void mouseClicked(
                    java.awt.event.MouseEvent evt) {

                if (evt.getClickCount() == 2) {
                    manageReturnRequest();
                }
            }
        });
    }

    // LOAD ALL CUSTOMER RETURN REQUESTS
    public void loadReturnRequests() {

        DefaultTableModel model =
                new DefaultTableModel(
                        new String[]{
                            "S.N",
                            "Request ID",
                            "Order ID",
                            "Customer",
                            "Product",
                            "Amount",
                            "Reason",
                            "Status",
                            "Admin Remark"
                        }, 0) {

            @Override
            public boolean isCellEditable(
                    int row, int column) {
                return false;
            }
        };

        requests = returnDAO.getAllRequests();

        int serial = 1;

        for (ReturnRequest request : requests) {

          String remark = request.getAdminRemark();

if (remark == null || remark.trim().isEmpty()) {
    remark = "No remark yet";
}

model.addRow(new Object[]{
    serial++,
    request.getRequestId(),
    request.getOrderId(),
    request.getCustomerName(),
    request.getProductName(),
    String.format(
            "Rs. %.2f",
            request.getProductPrice()
            * request.getProductQuantity()),
    request.getReturnReason(),
    request.getRequestStatus(),
    remark
});
        }

        view.getReturnTable().setModel(model);
    }

    // ADMIN APPROVES OR REJECTS REQUEST
    private void manageReturnRequest() {

        JTable table = view.getReturnTable();

        int selectedRow = table.getSelectedRow();

        if (selectedRow < 0
                || selectedRow >= requests.size()) {
            return;
        }

        ReturnRequest request = requests.get(selectedRow);
        // PREVENT REPEATED ADMIN DECISIONS
if (!"Pending".equalsIgnoreCase(
        request.getRequestStatus())) {

    JOptionPane.showMessageDialog(
            view,
            "This request has already been "
            + request.getRequestStatus() + ".");

    return;
}

        String details =
                "Request ID: " + request.getRequestId()
                + "\nOrder ID: " + request.getOrderId()
                + "\nCustomer: " + request.getCustomerName()
                + "\nEmail: " + request.getCustomerEmail()
                + "\nProduct: " + request.getProductName()
                + "\nQuantity: " + request.getProductQuantity()
                + "\nPrice: Rs. "
                + String.format("%.2f", request.getProductPrice())
                + "\nReason: " + request.getReturnReason()
                + "\nProblem: " + request.getProblemDescription()
                + "\nCurrent Status: " + request.getRequestStatus()
                + "\n\nChoose an action:";

        String[] options = {
            "Approve",
            "Reject",
            "Cancel"
        };

        int choice = JOptionPane.showOptionDialog(
                view,
                details,
                "Manage Return Request",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[2]);

        if (choice == 2 || choice == -1) {
            return;
        }

        String newStatus =
                choice == 0 ? "Approved" : "Rejected";

        String remark = JOptionPane.showInputDialog(
                view,
                "Enter admin remark:",
                "Admin Remark",
                JOptionPane.QUESTION_MESSAGE);

        if (remark == null) {
            return;
        }

        boolean updated = returnDAO.updateRequestStatus(
                request.getRequestId(),
                newStatus,
                remark.trim());

        if (updated) {

            JOptionPane.showMessageDialog(
                    view,
                    "Return request " + newStatus + " successfully.");

            loadReturnRequests();

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    "Unable to update return request.");
        }
    }
}
