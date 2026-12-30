
package dao;

import database.DataConnection;
import model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    // SAVE PRODUCT
    public boolean addProduct(Product product) {

        String sql = "INSERT INTO products "
                + "(product_name, description, category, price, "
                + "image_path, stock, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, product.getProductName());
            pst.setString(2, product.getDescription());
            pst.setString(3, product.getCategory());
            pst.setDouble(4, product.getPrice());
            pst.setString(5, product.getImagePath());
            pst.setInt(6, product.getStock());
            pst.setString(7, product.getStatus());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // GET ALL PRODUCTS
    public List<Product> getAllProducts() {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products ORDER BY id DESC";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Product product = new Product();

                product.setId(rs.getInt("id"));
                product.setProductName(rs.getString("product_name"));
                product.setDescription(rs.getString("description"));
                product.setCategory(rs.getString("category"));
                product.setPrice(rs.getDouble("price"));
                product.setImagePath(rs.getString("image_path"));
                product.setStock(rs.getInt("stock"));
                product.setStatus(rs.getString("status"));
                product.setPopular(rs.getBoolean("popular"));

                products.add(product);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }
    // UPDATE POPULAR STATUS
public boolean updatePopularStatus(int productId, boolean popular) {

    String sql = "UPDATE products SET popular = ? WHERE id = ?";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setBoolean(1, popular);
        pst.setInt(2, productId);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

// GET ONLY POPULAR PRODUCTS
public List<Product> getPopularProducts() {

    List<Product> products = new ArrayList<>();

    String sql = "SELECT * FROM products WHERE popular = TRUE ORDER BY id DESC";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql);
         ResultSet rs = pst.executeQuery()) {

        while (rs.next()) {

            Product product = new Product();

            product.setId(rs.getInt("id"));
            product.setProductName(rs.getString("product_name"));
            product.setDescription(rs.getString("description"));
            product.setCategory(rs.getString("category"));
            product.setPrice(rs.getDouble("price"));
            product.setImagePath(rs.getString("image_path"));
            product.setStock(rs.getInt("stock"));
            product.setStatus(rs.getString("status"));
            product.setPopular(rs.getBoolean("popular"));

            products.add(product);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return products;
}

// DELETE PRODUCT
public boolean deleteProduct(int productId) {

    String sql = "DELETE FROM products WHERE id = ?";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setInt(1, productId);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
// GET TOTAL PRODUCTS COUNT
public int getTotalProducts() {

    String sql = "SELECT COUNT(*) FROM products";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql);
         ResultSet rs = pst.executeQuery()) {

        if (rs.next()) {
            return rs.getInt(1);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return 0;
}
}
