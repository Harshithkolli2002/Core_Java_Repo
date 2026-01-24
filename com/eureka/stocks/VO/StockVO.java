package com.eureka.stocks.VO;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

//"Query the STOCK_FUNDAMENTALS table and print the data.
// We need the columns TICKER_SYMBOL, SECTOR_ID, MARKET_CAP, CURRENT_RATIO
//Create a class 'StockFundamentals' in package vo
//Create a class 'StockFundamentalsDao' in package dao. Add a method
// 'getStockFundamentals()' which returns a list of StockFundamentals objects
//Add an instance variable 'StockFundamentalsDao stockFundamentalsDao'
// in MarketAnalyticsService.
//Print the list that is returned."
public class StockVO implements  Comparable<StockVO>{
    @Override
    public int compareTo(StockVO o) {
        return this.getTicker_Symbol().compareTo(o.getTicker_Symbol());
    }

    private String Ticker_Symbol;
private int Sector_Id;
private int Subsector_Id;
private BigDecimal Market_Cap;
private BigDecimal Current_Ratio;

    public int getSubsector_Id() {
        return Subsector_Id;
    }

    public void setSubsector_Id(int subsector_Id) {
        Subsector_Id = subsector_Id;
    }

    public StockVO()
    {

    }

    public String getTicker_Symbol() {
        return Ticker_Symbol;
    }

    public void setTicker_Symbol(String ticker_Symbol) {
        Ticker_Symbol = ticker_Symbol;
    }

    public int getSector_Id() {
        return Sector_Id;
    }

    public void setSector_Id(int sector_Id) {
        Sector_Id = sector_Id;
    }

    public BigDecimal getMarket_Cap() {
        return Market_Cap;
    }

    public void setMarket_Cap(BigDecimal market_Cap) {
        Market_Cap = market_Cap;
    }

    public BigDecimal getCurrent_Ratio() {
        return Current_Ratio;
    }

    public void setCurrent_Ratio(BigDecimal current_Ratio) {
        Current_Ratio = current_Ratio;
    }

    @Override
    public String toString() {
        return "StockVO{" +
                "Ticker_Symbol='" + Ticker_Symbol + '\'' +
                ", Sector_Id=" + Sector_Id +
                ", Subsector_Id=" + Subsector_Id +
                ", Market_Cap=" + Market_Cap +
                ", Current_Ratio=" + Current_Ratio +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        StockVO stockVO = (StockVO) o;
        return Objects.equals(Ticker_Symbol, stockVO.Ticker_Symbol);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(Ticker_Symbol);
    }
}
