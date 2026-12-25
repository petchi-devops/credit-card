package com.banking.credit;

public class CreditApplication {

    public static void main(String[] args) {

        System.out.println("Banking Credit Service Started");

        double balance = 10000;
        double creditAmount = 5000;

        balance = balance + creditAmount;

        System.out.println("Credited Amount: " + creditAmount);
        System.out.println("Available Balance: " + balance);
    }
}