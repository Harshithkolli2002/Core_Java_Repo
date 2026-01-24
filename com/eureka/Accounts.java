package com.eureka;

public class Accounts {
    protected int accountNum;
    protected double accBal;
    public Accounts(int accountNum, double accBal)
    {
        this.accountNum=accountNum;
        this.accBal=accBal;
    }
    public double withDraw(int amount)
    {
        if(accBal>amount)
        {
            accBal=accBal-amount;
        }
        return accBal;
    }
    public double deposit(int amount )
    {
        double accbal=accBal+amount;
        return accbal;
    }


}
