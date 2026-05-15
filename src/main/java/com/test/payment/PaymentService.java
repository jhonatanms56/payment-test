package com.test.payment;

import java.util.List;

public interface PaymentService {
    void add(Payment payment);
    List<Payment> retrieveAllPayments();
    List<Payment> retrievePaymentsByStaus(String status);
}
