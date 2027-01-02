package dao;

import database.DataConnection;
import model.ProductReviewModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductReviewDAO {

    // GET DELIVERED PRODUCTS WITH PRODUCT DETAILS
    public List<ProductReviewModel> getDeliveredProducts(int userId) {

        List<ProductReviewModel> products = new ArrayList<>();

        String sql = "SELECT "
        + "o.order_id, o.user_id, o.customer_name, "
        + "oi.product_id, oi.product_name, "
        + "p.image_path, p.category, p.description "
        + "FROM orders o "
        + "INNER JOIN order_items oi ON o.order_id = oi.order_id "
        + "LEFT JOIN products p ON oi.product_id = p.id "
        + "WHERE o.user_id = ? "
        + "AND LOWER(TRIM(o.order_status)) = 'received' "
        + "ORDER BY o.order_date DESC";
        
        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, userId);

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {

                    ProductReviewModel product = new ProductReviewModel();

                    product.setOrderId(rs.getInt("order_id"));
                    product.setUserId(rs.getInt("user_id"));
                    product.setCustomerName(rs.getString("customer_name"));
                    product.setProductId(rs.getInt("product_id"));
                    product.setProductName(rs.getString("product_name"));
                    product.setProductImage(rs.getString("image_path"));
                    product.setCategory(rs.getString("category"));
                    product.setDescription(rs.getString("description"));

                    products.add(product);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }
    // SAVE CUSTOMER PRODUCT REVIEW
public boolean saveReview(ProductReviewModel review) {

    String sql = "INSERT INTO product_reviews "
            + "(user_id, order_id, product_id, customer_name, "
            + "product_name, rating, comment) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setInt(1, review.getUserId());
        pst.setInt(2, review.getOrderId());

        if (review.getProductId() > 0) {
            pst.setInt(3, review.getProductId());
        } else {
            pst.setNull(3, java.sql.Types.INTEGER);
        }

        pst.setString(4, review.getCustomerName());
        pst.setString(5, review.getProductName());
        pst.setInt(6, review.getRating());
        pst.setString(7, review.getComment());

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}


// UPDATE EXISTING CUSTOMER REVIEW
public boolean updateReview(ProductReviewModel review) {

    String sql = "UPDATE product_reviews "
            + "SET rating = ?, comment = ?, "
            + "review_date = CURRENT_TIMESTAMP "
            + "WHERE review_id = ? AND user_id = ?";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setInt(1, review.getRating());
        pst.setString(2, review.getComment());
        pst.setInt(3, review.getReviewId());
        pst.setInt(4, review.getUserId());

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}


 // GET REVIEWS SUBMITTED BY A PARTICULAR CUSTOMER
public List<ProductReviewModel> getCustomerReviews(int userId) {

    List<ProductReviewModel> reviews = new ArrayList<>();

    String sql = "SELECT r.*, "
            + "p.image_path, p.category, p.description "
            + "FROM product_reviews r "
            + "LEFT JOIN products p ON r.product_id = p.id "
            + "WHERE r.user_id = ? "
            + "ORDER BY r.review_date DESC";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setInt(1, userId);

        try (ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                ProductReviewModel review = new ProductReviewModel();

                review.setReviewId(rs.getInt("review_id"));
                review.setUserId(rs.getInt("user_id"));
                review.setOrderId(rs.getInt("order_id"));
                review.setProductId(rs.getInt("product_id"));
                review.setCustomerName(rs.getString("customer_name"));
                review.setProductName(rs.getString("product_name"));
                review.setProductImage(rs.getString("image_path"));
                review.setCategory(rs.getString("category"));
                review.setDescription(rs.getString("description"));
                review.setRating(rs.getInt("rating"));
                review.setComment(rs.getString("comment"));
                review.setReviewDate(rs.getString("review_date"));

                reviews.add(review);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return reviews;
}


// GET ALL CUSTOMER REVIEWS FOR ADMIN
public List<ProductReviewModel> getAllReviews() {

    List<ProductReviewModel> reviews = new ArrayList<>();

    String sql = "SELECT r.*, "
            + "p.image_path, p.category, p.description "
            + "FROM product_reviews r "
            + "LEFT JOIN products p ON r.product_id = p.id "
            + "ORDER BY r.review_date DESC";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql);
         ResultSet rs = pst.executeQuery()) {

        while (rs.next()) {

            ProductReviewModel review = new ProductReviewModel();

            review.setReviewId(rs.getInt("review_id"));
            review.setUserId(rs.getInt("user_id"));
            review.setOrderId(rs.getInt("order_id"));
            review.setProductId(rs.getInt("product_id"));
            review.setCustomerName(rs.getString("customer_name"));
            review.setProductName(rs.getString("product_name"));
            review.setProductImage(rs.getString("image_path"));
            review.setCategory(rs.getString("category"));
            review.setDescription(rs.getString("description"));
            review.setRating(rs.getInt("rating"));
            review.setComment(rs.getString("comment"));
            review.setReviewDate(rs.getString("review_date"));

            reviews.add(review);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return reviews;
}
}