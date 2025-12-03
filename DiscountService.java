package com.scd.refactored;

public class DiscountService {
    
    // Logic refactored from "verify_discount"
    public double applyDiscount(UserType type, double total) {
        switch (type) {
            case REGULAR: 
                return total - 5;
            case PREMIUM: 
                return total + 5; // Original code added 5 for type 2
            case VIP: 
                return total - 10; // Assuming type 3 was VIP/Special
            default: 
                return total;
        }
    }
}