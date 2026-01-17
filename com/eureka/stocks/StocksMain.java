package com.eureka.stocks;


import com.eureka.stocks.VO.SectorVO;
import com.eureka.stocks.VO.StockVO;
import com.eureka.stocks.VO.SubSectorVO;
import com.eureka.stocks.dao.LookUpDao;
import com.eureka.stocks.dao.StockFundamentalsDao;
import com.eureka.stocks.service.MarketAnalyticsService;


import java.util.List;

public class StocksMain {
    public static void main(String[] args) {
        try(LookUpDao lookUpDAO = new LookUpDao();
            StockFundamentalsDao stockFundamentalsDao=new StockFundamentalsDao();){ //try-with resources construct

            //Injecting an instance of LookUpDAO to the constructor of MarketAnalyticsService, as it is a dependency that
            //is needed for the MarketAnalyticsService instance to function
            MarketAnalyticsService marketAnaService = new MarketAnalyticsService(lookUpDAO,stockFundamentalsDao);

            //Get All Sector Information from the database
            List<SectorVO> allSectorsList = marketAnaService.getAllSectors();
            System.out.println("NUmber of sectors returned from db is "+allSectorsList.size());

            int subSectorID = 283;
            //Get SubSector details from the database for the subSectorID listed above
            SubSectorVO subSector = marketAnaService.getSingleSubSector(subSectorID);
            System.out.println("SubSector retrieved is "+subSector);
            List<StockVO> allStocks= marketAnaService.getAllStocks();
            System.out.println("Number of stocks in StockTable "+allStocks.size());
            List<SubSectorVO> getallStocks=marketAnaService.getAllSubSectorss();
            System.out.println("Number of SubSectors "+getallStocks.size());

             List<SectorVO> SortedSector=marketAnaService.getAllSectorsSort();
             System.out.println(SortedSector);
             List<SubSectorVO> SortedSubSector=marketAnaService.getALlSubSectors();
             System.out.println(SortedSubSector);
             List<StockVO> SortedSTocks=marketAnaService.getAllStockFundamentals();
             System.out.println(SortedSTocks);
             System.out.println("Sorted By names"+marketAnaService.getALLSubSectorNames().size());
        } catch (Exception e) {
            e.printStackTrace();
        }



    }
}
