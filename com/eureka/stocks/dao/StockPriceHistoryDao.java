package com.eureka.stocks.dao;

import com.eureka.stocks.VO.StockPriceHistrory;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StockPriceHistoryDao extends BaseDAO {

    public StockPriceHistoryDao()
    {
        super();
    }


    public List<StockPriceHistrory> StockPricehistoryDao(String ticker, LocalDate fromDate, LocalDate toDate)  {
        String priceHistory= """
                select\s
                 sph.ticker_symbol ,
                 sph.trading_date ,
                 sph.open_price,
                 sph.close_price,
                 sph.high_price ,
                 sph.low_price\s
                 from endeavour.stocks_price_history sph\s
                 where sph.ticker_symbol =?
                 and sph.trading_date between ? and ?
                \s
                
                """;
        List<StockPriceHistrory> priceHistoryList=new ArrayList<>();
        try {

            PreparedStatement preparedStatement=connection.prepareStatement(priceHistory);
            preparedStatement.setString(1,ticker);
            preparedStatement.setDate(2, Date.valueOf(fromDate));
            preparedStatement.setDate(3,Date.valueOf(toDate));
            ResultSet resultSet=preparedStatement.executeQuery();
            while(resultSet.next()){
                StockPriceHistrory stockPriceHistrory=new StockPriceHistrory(
                        resultSet.getString("ticker_symbol"),
                        resultSet.getDate("trading_Date").toLocalDate()
                );
                stockPriceHistrory.setClosePrice(resultSet.getBigDecimal("open_Price"));
                stockPriceHistrory.setClosePrice(resultSet.getBigDecimal("close_Price"));
                stockPriceHistrory.setClosePrice(resultSet.getBigDecimal("high_price"));
                stockPriceHistrory.setClosePrice(resultSet.getBigDecimal("low_price"));
                priceHistoryList.add(stockPriceHistrory);

            }
            return priceHistoryList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
