package org.key0.strategy.Guru;

public interface PayStrategy {
    boolean pay(int paymentAmount);
    void collectPaymentDetails();
}
