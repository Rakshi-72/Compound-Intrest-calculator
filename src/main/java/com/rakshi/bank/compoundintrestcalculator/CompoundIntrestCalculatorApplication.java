package com.rakshi.bank.compoundintrestcalculator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CompoundIntrestCalculatorApplication {

    public static void main(String[] args) {
        SpringApplication.run(CompoundIntrestCalculatorApplication.class, args);
            BankApplication.start();
    }

}
