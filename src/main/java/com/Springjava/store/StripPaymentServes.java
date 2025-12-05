package com.Springjava.store;

public class StripPaymentServes implements PaymentService {
    public void process(double amount) {
        System.out.println("Strip");
        System.out.println("amount :" + amount);
    }
}
