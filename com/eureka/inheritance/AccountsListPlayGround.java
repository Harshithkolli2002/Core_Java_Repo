package com.eureka.inheritance;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class AccountsListPlayGround {
    public static void main(String[] args) {
        List<ChekingAccount> chekingAccountList=new ArrayList<>();
        ChekingAccount chekingAccount1=new ChekingAccount("CHk1",new BigDecimal("100"));
        ChekingAccount chekingAccount2=new ChekingAccount("CHk2",new BigDecimal("200"));
        chekingAccountList.add(chekingAccount1);
        chekingAccountList.add(chekingAccount2);
        chekingAccount1.deposit(new BigDecimal("10"));
        chekingAccount1.withDrawal(new BigDecimal("10"));
        chekingAccount2.deposit(new BigDecimal("10"));
        chekingAccount2.withDrawal(new BigDecimal("10"));

        List<SavingAccount>savingAccountsList=new ArrayList<>();
        SavingAccount savingAccount1=new SavingAccount("SAV1",new BigDecimal("100"));
        SavingAccount savingAccount2=new SavingAccount("SAV2",new BigDecimal("200"));
        savingAccountsList.add(savingAccount1);
        savingAccountsList.add(savingAccount2);
        savingAccount1.deposit(new BigDecimal("15"));
        savingAccount1.withDrawal(new BigDecimal("15"));

        List<Account>accountList=new ArrayList<>();
        accountList.add(chekingAccount1);
        accountList.add(chekingAccount2);
        accountList.add(savingAccount1);
        accountList.add(savingAccount2);
        calculateBankBal(accountList);
        anotherCalculateBankAccountTotals(chekingAccountList);
        anotherCalculateBankAccountTotals(savingAccountsList);
        anotherCalculateBankAccountTotals(accountList);
    }
    private static void anotherCalculateBankAccountTotals(List<? extends Account>accountList){
        BigDecimal totalBankBal=new BigDecimal("0");
        for (Account eachaccount : accountList) {
            totalBankBal=totalBankBal.add(eachaccount.getAccountBalance());
        }
           System.out.println("using generic method for adding the Bal"+totalBankBal);
    }

    private static void calculateBankBal(List<Account>accountList)
    {
        BigDecimal totalBankBal=BigDecimal.ZERO;
        for (Account eachAccount : accountList) {
            totalBankBal=totalBankBal.add(eachAccount.getAccountBalance());
        }
        System.out.println(totalBankBal);


    }

}
