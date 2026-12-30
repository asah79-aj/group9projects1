package model;

import dao.UserDAO;
import dao.ProductDAO;
import dao.OrderDAO;
import dao.PaymentDAO;
import java.util.List;


public class AdminDashboardModel {

    private final UserDAO userDAO;
    private final ProductDAO productDAO;
    private final OrderDAO orderDAO;
    private final PaymentDAO paymentDAO;

    public AdminDashboardModel() {
        this.userDAO = new UserDAO();
        this.productDAO = new ProductDAO();
        this.orderDAO = new OrderDAO();
        this.paymentDAO = new PaymentDAO();
    }

    public int getTotalUsers() {
        return userDAO.getTotalUsers();
    }

    public int getTotalProducts() {
        return productDAO.getTotalProducts();
    }

    public int getTotalOrders() {
        return orderDAO.getTotalOrders();
    }

    public double getTotalSales() {
        return paymentDAO.getTotalSales();
    }
    // GET SALES FOR EACH PAID ORDER
public List<Payment> getSalesByOrder() {
    return paymentDAO.getSalesByOrder();
}
}