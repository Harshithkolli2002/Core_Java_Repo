package com.eureka.inheritance;

import java.math.BigDecimal;

public class AccountsPlayGround {
    public static void main(String[] args) {
       ChekingAccount checkingAccount1=new ChekingAccount("CHK1",new BigDecimal("100"));
       SavingAccount savingAccount1=new SavingAccount("SAV1",new BigDecimal("100"));
//       checkingAccount1.withDrawal(new BigDecimal("10"));
       System.out.println("Balance after deposit in acct num "
               +checkingAccount1.accountNumber+" is "+checkingAccount1.deposit(new BigDecimal("20")));
        System.out.println( "Balance after withDrawal in acct num "
                +checkingAccount1.accountNumber+" is " +checkingAccount1.withDrawal(new BigDecimal("10")));
        System.out.println("Balance after deposit in acct num "
                +savingAccount1.accountNumber+" is "+savingAccount1.deposit(new BigDecimal("20")));
        System.out.println( "Balance after withDrawal in acct num "
                +savingAccount1.accountNumber+" is " +savingAccount1.withDrawal(new BigDecimal("10")));
        System.out.println("Balance after intrest rate has been added to the savings "+savingAccount1.depositIntrestAcct());
        //polymorphism-super class reference variable point to a sub class object
        Account checkingAccount2= new ChekingAccount("CHK2",new BigDecimal("100"));
        Account savingsAccount2=new SavingAccount("SAV2",new BigDecimal("200"));
        checkingAccount1.printAccountDetails();
        checkingAccount2.printAccountDetails();
        savingsAccount2.printAccountDetails();
        savingAccount1.printAccountDetails();

        System.out.println(checkingAccount2.deposit(new BigDecimal("15")));
        System.out.println(checkingAccount2.withDrawal(new BigDecimal("15")));
        System.out.println("Balance in checking Account "+checkingAccount2.getAccountNumber()+"is "+checkingAccount2.getAccountBalance());
        System.out.println(savingsAccount2.deposit(new BigDecimal("15")));
        System.out.println(savingsAccount2.withDrawal(new BigDecimal("15")));
        System.out.println("Balance in savings  Account "+savingsAccount2.getAccountNumber()+"is "+savingsAccount2.getAccountBalance());
        System.out.println("is checking account an account ?"+(checkingAccount2 instanceof Account));
       System.out.println("checkingsAcc2"+checkingAccount2);
        Account[] axxountArray=new Account[]{checkingAccount1,savingAccount1,checkingAccount2,savingsAccount2};
        calculateTotalBankDepositBal(axxountArray);
    }
    /**
     * Method that takes an account array and calculates the total bank bal
     * @param axxountArray
     */
    private static void calculateTotalBankDepositBal(Account[] axxountArray) {
        BigDecimal totalBankBal=BigDecimal.ZERO;
        for(Account eachAccount:axxountArray)
        {
            totalBankBal=totalBankBal.add(eachAccount.getAccountBalance());
        }
        System.out.println("Total bank bal is "+totalBankBal);
    }

}
