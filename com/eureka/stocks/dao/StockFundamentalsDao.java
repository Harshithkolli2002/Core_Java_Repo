package com.eureka.stocks.dao;

import com.eureka.stocks.VO.StockVO;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StockFundamentalsDao extends BaseDAO{

public List<StockVO>  getStockFundamentals()
{

    String getAllStocks= """
             select
            sl.ticker_Symbol,
            sl.sector_id,
            sl.subsector_id,
            sl.market_cap,
            sl.current_ratio
             from
             endeavour.stock_fundamentals sl""";
    List<StockVO> allStock=new ArrayList<>();
    try {
        PreparedStatement preparedStatement= connection.prepareStatement(getAllStocks);
        ResultSet resultSet=preparedStatement.executeQuery();
        while(resultSet.next())
        {
            StockVO stockVO=new StockVO();
            stockVO.setTicker_Symbol(resultSet.getString("ticker_Symbol"));
            stockVO.setSector_Id(resultSet.getInt("sector_id"));
            stockVO.setMarket_Cap(BigDecimal.valueOf(resultSet.getLong("market_cap")));
            stockVO.setCurrent_Ratio(resultSet.getBigDecimal("current_ratio"));
            stockVO.setSubsector_Id(resultSet.getInt("Subsector_Id"));
            allStock.add(stockVO);
        }
        return allStock;

    } catch (SQLException e) {
        throw new RuntimeException(e);
    }

}


}
