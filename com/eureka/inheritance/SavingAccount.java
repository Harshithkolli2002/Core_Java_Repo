package com.eureka.inheritance;

import java.math.BigDecimal;

public class SavingAccount extends Account {
   private static final BigDecimal savingsAPR=new BigDecimal("3.0");
    public SavingAccount(String accountNumber, BigDecimal accountBalance) {
        super(accountNumber, accountBalance);
    }
    //
    public BigDecimal depositIntrestAcct()
    {
        BigDecimal intrestRateAmnt=accountBalance.multiply(savingsAPR).divide(new BigDecimal(100));
        super.deposit(intrestRateAmnt);
        return accountBalance;
    }
    void printAccountDetails()
    {
        System.out.println("savingAcccount# " + getAccountNumber() + "Account Balance:" + getAccountBalance() + "Intrest rate" +savingsAPR );
    }
}
