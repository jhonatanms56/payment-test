package com.test.payment;


import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Challenge {
    public static void main(String[] args) {

        PaymentService paymentService = new PaymentProcessor();
        paymentService.add(new Payment("payment10", 10.0, "USD", "PENDING"));
        paymentService.add(new Payment("payment1", 2.0, "USD", "PENDING"));
        paymentService.add(new Payment("payment2", 3.0, "USD", "COMPLETED"));
        paymentService.add(new Payment("payment3", 4.0, "USD", "PENDING"));
        paymentService.add(new Payment("payment4", 7.0, "USD", "COMPLETED"));

        //All payments
        System.out.println(paymentService.retrieveAllPayments());

        //PaymentByStatus
        System.out.println(paymentService.retrievePaymentsByStaus("PENDING"));

        //Total number of payments
        long count = paymentService.retrieveAllPayments().stream().count();
        System.out.println("Total number of payments : " + count );


        //Total amount of succesfull payments
        double totalAmount = paymentService.retrieveAllPayments().stream()
                .filter(payment -> "COMPLETED".equals(payment.status()))
                .mapToDouble(Payment::amount).sum();

        System.out.println("Total amount Successful payment: " + totalAmount);

        //Average amount
        double avgAmount = paymentService.retrieveAllPayments().stream()
                .filter(payment -> "COMPLETED".equals(payment.status()))
                .mapToDouble(Payment::amount).average().orElse(0.0);

        System.out.println("Average amount of Successful payment is: " + avgAmount);

        // Sort payments by amount (descending).
        List<Payment> sortedAmountList = paymentService.retrieveAllPayments().stream().sorted(Comparator.comparing(Payment::amount).reversed()).toList();
        System.out.println("##### Sorted amount list ######");
        for(Payment payment: sortedAmountList){
            System.out.println(payment.amount());
        }
    }

}
