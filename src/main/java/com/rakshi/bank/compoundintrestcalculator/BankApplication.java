package com.rakshi.bank.compoundintrestcalculator;

import java.util.Scanner;

public class BankApplication {

    // Interest rate tiers as constants for better maintainability
    private static final double RATE_TIER_1 = 9.0;  // <= 1 year
    private static final double RATE_TIER_2 = 10.0; // 1-2 years
    private static final double RATE_TIER_3 = 11.0; // 2-3 years
    private static final double RATE_TIER_4 = 12.0; // > 3 years

    public static void start() {
        Scanner scanner = new Scanner(System.in);
        boolean continueRunning = true;

        System.out.println("=== Welcome to Bank Compound Interest Calculator ===");
        
        while (continueRunning) {
            try {
                System.out.print("\nEnter principal amount: ");
                double principalAmount = scanner.nextDouble();
                
                System.out.print("Enter period (in years): ");
                double period = scanner.nextDouble();
                
                // Input validation
                if (principalAmount <= 0 || period <= 0) {
                    System.out.println("Principal amount and period must be positive values.");
                } else {
                    Account account = createBankAccount(principalAmount, period);
                    double finalAmount = calculateCompoundInterest(account);
                    displayResults(account, finalAmount);
                }
                
                // Ask user if they want to continue
                System.out.print("\nDo you want to calculate again? (y/n): ");
                String response = scanner.next().toLowerCase();
                
                if (!response.equals("y") && !response.equals("yes")) {
                    continueRunning = false;
                    System.out.println("Thank you for using the Bank Calculator. Goodbye!");
                }
                
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter valid numbers.");
                scanner.nextLine(); // Clear the invalid input
            }
        }
        
        scanner.close();
    }

    private static Account createBankAccount(double principalAmount, double period) {
        double interestRate = getInterestRateByPeriod(period);
        return new Account(interestRate, principalAmount, period);
    }

    private static double getInterestRateByPeriod(double period) {
        if (period <= 1) {
            return RATE_TIER_1;
        } else if (period <= 2) {
            return RATE_TIER_2;
        } else if (period <= 3) {
            return RATE_TIER_3;
        } else {
            return RATE_TIER_4;
        }
    }

    private static double calculateCompoundInterest(Account account) {
        double principal = account.getPrincipleAmount();
        double rate = account.getInterestRate() / 100.0;
        double time = account.getPeriod();
        
        double amount = principal * Math.pow(1 + rate, time);
        
        // Round to 2 decimal places for currency
        return Math.round(amount * 100.0) / 100.0;
    }

    private static void displayResults(Account account, double finalAmount) {
        double interest = finalAmount - account.getPrincipleAmount();
        
        System.out.println("\n=== Account Summary ===");
        System.out.printf("Principal Amount: $%.2f%n", account.getPrincipleAmount());
        System.out.printf("Period: %.1f years%n", account.getPeriod());
        System.out.printf("Interest Rate: %.1f%%%n", account.getInterestRate());
        System.out.printf("Interest Earned: $%.2f%n", interest);
        System.out.printf("Final Amount: $%.2f%n", finalAmount);
    }
}
