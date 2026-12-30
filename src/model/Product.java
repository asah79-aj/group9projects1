
package model;

public class Product {

    private int id;
    private String productName;
    private String description;
    private String category;
    private double price;
    private String imagePath;
    private int stock;
    private String status;
    private boolean popular;

    public Product() {
    }

    public Product(String productName, String description,
            String category, double price, String imagePath,
            int stock) {

        this.productName = productName;
        this.description = description;
        this.category = category;
        this.price = price;
        this.imagePath = imagePath;
        this.stock = stock;
        this.status = "Active";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public boolean isPopular() {
    return popular;
}

public void setPopular(boolean popular) {
    this.popular = popular;
}
}
