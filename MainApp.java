package com.scd.refactored;

public class MainApp {
    public static void main(String[] args) {
        // 1. Setup Services
        ShippingService shipping = new ShippingService();
        OrderProcessor processor = new OrderProcessor();
        
        // 2. Create Data (Mocking user input)
        Customer ali = new Customer("Ali", "Karachi", UserType.REGULAR);
        
        // Product ID 101, Qty 2, Price 999.99, Urgent=true, Notes="..."
        Order alisOrder = new Order(101, 2, 999.99, true, "Handle carefully");

        // 3. Execute Order Processing
        processor.process(ali, alisOrder, PaymentType.CASH);

        // 4. Calculate Shipping independently
        int shipCost = shipping.calculateCost(35);
        System.out.println("Shipping cost: " + shipCost);

        // 5. Export Logs
        processor.getLogger().exportLogs();
        
        // 6. Notify user
        processor.notifyUser(ali, "Your order has been processed successfully!");
    }
}
