package com.rakshi.bank.compoundintrestcalculator;

public class Account {
    private Double interestRate;
    private Double principleAmount;
    private Double period;
    private Double amount;

    public Double getInterestRate() {
        return interestRate;
    }

    public Account(Double interestRate, Double principleAmount, Double period) {
        this.interestRate = interestRate;
        this.principleAmount = principleAmount;
        this.period = period;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }

    public Double getPrincipleAmount() {
        return principleAmount;
    }

    public void setPrincipleAmount(Double principleAmount) {
        this.principleAmount = principleAmount;
    }

    public Double getPeriod() {
        return period;
    }

    public void setPeriod(Double period) {
        this.period = period;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}
