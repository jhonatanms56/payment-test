package com.test.payment;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class PaymentProcessor implements PaymentService {

    Map<Integer, Payment> paymentList = new HashMap<>();
    AtomicInteger autoIncrement = new AtomicInteger();

    @Override
    public void add(Payment payment) {
        int i = autoIncrement.incrementAndGet();
        paymentList.put(i, payment);
    }

    @Override
    public List<Payment> retrieveAllPayments() {
        return paymentList.values().stream().toList();
    }

    @Override
    public List<Payment> retrievePaymentsByStaus(String status) {
        return paymentList.values().stream().filter(payment -> status.equals(payment.status())).toList();
    }
}
