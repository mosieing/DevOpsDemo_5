package ch.zhaw.iwi.devops.demo;

public class DiscountCalculator {

public double calculateFinalPrice(double amount, boolean vip) {
    if (amount < 0) {
        throw new IllegalArgumentException("Amount must not be negative");
    }

    double discount = 0.0;

    if (amount >= 100) {
        discount += 0.10;
    }

    if (vip) {
        discount += 0.05;
    }

    return amount * (1 - discount);
}
    
}