package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CartModel {

    private List<CartItem> items;

    public CartModel() {
        this.items = new ArrayList<>();
    }

    public CartModel(List<CartItem> items) {
        setItems(items);
    }

    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void setItems(List<CartItem> items) {
        this.items = items == null
                ? new ArrayList<>()
                : new ArrayList<>(items);
    }

    public double getTotalAmount() {
        double total = 0;

        for (CartItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int getTotalQuantity() {
        int total = 0;

        for (CartItem item : items) {
            total += item.getQuantity();
        }

        return total;
    }
}