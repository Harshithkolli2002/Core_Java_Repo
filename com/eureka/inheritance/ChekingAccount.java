package com.eureka.inheritance;

import java.math.BigDecimal;
import java.math.BigInteger;

public class ChekingAccount extends Account{
    private static BigDecimal cashBack=new BigDecimal("2.0");
    public ChekingAccount(String accountNumber, BigDecimal accountBalance)
    {
        super(accountNumber, accountBalance);
    }
    //@overriding

    @Override
    public BigDecimal withDrawal(BigDecimal withDrawlAmnt)
    {
        BigDecimal cashBackAmnt= withDrawlAmnt.multiply(cashBack.divide(new BigDecimal(100)));
        accountBalance=accountBalance.subtract(withDrawlAmnt);
        super.deposit(cashBackAmnt);
        return getAccountBalance();
    }
    void printAccountDetails()
    {
        System.out.println("chechink Acccount# "+ getAccountNumber()+",Account Balance:"+getAccountBalance()+"cashBackrate"+cashBack);
    }


    }

