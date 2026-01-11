package com.eureka.inheritance;

import java.math.BigDecimal;

public abstract class Account {/// absrtract classes cannot have objects created from them
    protected String accountNumber;
    protected BigDecimal accountBalance;
  private Account()
  {
  }
  public Account(String accountNumber, BigDecimal accountBalance) {
        this.accountNumber = accountNumber;
        this.accountBalance = accountBalance;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public BigDecimal getAccountBalance() {
        return accountBalance;
    }

    /**
     *The withdrawal mtd
     * @param withDrawlAmnt
     * @return getAccount bal mtd
     */
    public BigDecimal withDrawal(BigDecimal withDrawlAmnt)
    {
        accountBalance=accountBalance.subtract(withDrawlAmnt);
        return getAccountBalance();
    }

    /**
     *this method will help in depositing money in account and returning the bal
     * @param depositAmount
     * @return getAccountBal
     */
    public BigDecimal deposit(BigDecimal depositAmount)
    {
        accountBalance=accountBalance.add(depositAmount);
        return getAccountBalance();
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber='" + accountNumber + '\'' +
                ", accountBalance=" + accountBalance +
                '}';
    }

    abstract void printAccountDetails();





}
