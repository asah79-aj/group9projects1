
package model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class RecentOrderModel {

    private int orderId;
    private int userId;
    private String customerName;
    private String customerEmail;
    private String productName;
    private int quantity;
    private BigDecimal totalAmount;
    private String orderStatus;
    private Timestamp orderDate;

    public RecentOrderModel(int orderId, int userId,
            String customerName, String customerEmail,
            String productName, int quantity,
            BigDecimal totalAmount, String orderStatus,
            Timestamp orderDate) {

        this.orderId = orderId;
        this.userId = userId;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.productName = productName;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
        this.orderDate = orderDate;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getUserId() {
        return userId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public Timestamp getOrderDate() {
        return orderDate;
    }
}
