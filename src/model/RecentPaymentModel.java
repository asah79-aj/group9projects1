package model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class RecentPaymentModel {

    private int paymentId;
    private int orderId;
    private String customerName;
    private String paymentMethod;
    private String transactionId;
    private String paymentStatus;
    private BigDecimal amount;
    private Timestamp paymentDate;

    public RecentPaymentModel(int paymentId, int orderId,
            String customerName, String paymentMethod,
            String transactionId, String paymentStatus,
            BigDecimal amount, Timestamp paymentDate) {

        this.paymentId = paymentId;
        this.orderId = orderId;
        this.customerName = customerName;
        this.paymentMethod = paymentMethod;
        this.transactionId = transactionId;
        this.paymentStatus = paymentStatus;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    public int getPaymentId() { return paymentId; }
    public int getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getTransactionId() { return transactionId; }
    public String getPaymentStatus() { return paymentStatus; }
    public BigDecimal getAmount() { return amount; }
    public Timestamp getPaymentDate() { return paymentDate; }
}