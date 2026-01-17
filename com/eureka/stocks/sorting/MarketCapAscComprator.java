package com.eureka.stocks.sorting;

import com.eureka.stocks.VO.StockVO;

import java.util.Comparator;

public class MarketCapAscComprator implements Comparator<StockVO> {
    @Override
    public int compare(StockVO o1, StockVO o2) {
        return o1.getMarket_Cap().compareTo(o2.getMarket_Cap());
    }


}
