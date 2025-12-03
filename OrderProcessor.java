package com.scd.refactored;

import java.io.FileWriter;
import java.io.IOException;

public class OrderProcessor {
    private static final int BASE_FEE_A = 10;
    private static final int BASE_FEE_B = 20;
    
    private DiscountService discountService = new DiscountService();
    private LoggerService loggerService = new LoggerService();

    public void process(Customer customer, Order order, PaymentType paymentType) {
        loggerService.log("Start:" + customer.getName());
        System.out.println("Processing order...");

        // 1. Validate and Adjust
        order.adjustQuantityForUrgency();
        if (!order.isValid()) {
            System.out.println("Invalid quantity or price");
            return;
        }

        // 2. Calculate
        double rawTotal = order.calculateBaseTotal() + BASE_FEE_A + BASE_FEE_B;
        double finalTotal = discountService.applyDiscount(customer.getType(), rawTotal);

        // 3. Persist (Mocking file write)
        saveOrderToFile(customer, order, finalTotal);

        // 4. Process Payment View
        System.out.println(paymentType + " payment processed.");

        // 5. Report
        printReceipt(customer, order, finalTotal);

        loggerService.log("End:" + customer.getName());
    }

    private void saveOrderToFile(Customer customer, Order order, double total) {
        try {
            FileWriter fw = new FileWriter("order_data.txt", true);
            fw.write("U:" + customer.getName() + " P:" + order.getProductId() + " T:" + total + "\n");
            fw.close();
        } catch (IOException ex) {
            System.out.println("Write error");
        }
    }

    private void printReceipt(Customer customer, Order order, double total) {
        System.out.println("----- ORDER SUMMARY -----");
        System.out.println("User: " + customer.getName());
        System.out.println("Product ID: " + order.getProductId());
        System.out.println("Total: " + total);
    }
    
    public LoggerService getLogger() { return loggerService; }
    
    public void notifyUser(Customer customer, String message) {
        System.out.println("Notification for " + customer.getName() + ": " + message);
    }
}
