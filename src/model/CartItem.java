
package model;

public class CartItem {

    private int id;
    private int userId;
    private Product product;
    private String selectedColour;
    private int quantity;

    public CartItem() {
    }

    public CartItem(int id, int userId, Product product,
            String selectedColour, int quantity) {

        this.id = id;
        this.userId = userId;
        this.product = product;
        this.selectedColour = selectedColour;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public String getSelectedColour() {
        return selectedColour;
    }

    public void setSelectedColour(String selectedColour) {
        this.selectedColour = selectedColour;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return product.getPrice() * quantity;
    }
}
