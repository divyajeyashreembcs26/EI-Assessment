package com.patterns.behavioral;

interface PaymentStrategy {
    void pay(int amount);
}

class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}

class PayPalPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using PayPal");
    }
}

public class StrategyExample {
    private PaymentStrategy strategy;
    public void setPaymentStrategy(PaymentStrategy strategy) { this.strategy = strategy; }
    public void payAmount(int amount) { strategy.pay(amount); }

    public static void main(String[] args) {
        StrategyExample se = new StrategyExample();
        se.setPaymentStrategy(new CreditCardPayment());
        se.payAmount(100);
        se.setPaymentStrategy(new PayPalPayment());
        se.payAmount(200);
    }
}
