package com.scd.refactored;

public class Order {
    private int productId;
    private int quantity;
    private double price;
    private boolean isUrgent;
    private String notes;

    public Order(int productId, int quantity, double price, boolean isUrgent, String notes) {
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
        this.isUrgent = isUrgent;
        this.notes = notes;
    }

    public void adjustQuantityForUrgency() {
        if (isUrgent) {
            this.quantity += 1; // Logic from original assignment: urgent adds 1 to qty
        }
    }

    public boolean isValid() {
        return quantity > 0 && price > 0;
    }

    public double calculateBaseTotal() {
        return quantity * price;
    }
    
    public int getProductId() { return productId; }
}
