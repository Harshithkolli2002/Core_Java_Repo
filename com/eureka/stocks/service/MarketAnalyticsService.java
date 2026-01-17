package com.eureka.stocks.service;


import com.eureka.stocks.VO.SectorVO;
import com.eureka.stocks.VO.StockVO;
import com.eureka.stocks.VO.SubSectorVO;
import com.eureka.stocks.dao.LookUpDao;
import com.eureka.stocks.dao.StockFundamentalsDao;
import com.eureka.stocks.sorting.MarketCapAscComprator;
import com.eureka.stocks.sorting.MarketCapDescCompratot;
import com.eureka.stocks.sorting.SubSectorNameComprator;


import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MarketAnalyticsService {
    private LookUpDao lookUpDAO; //instance variable, it's also a dependency
    private StockFundamentalsDao stockFundamentalsDao;

    private MarketAnalyticsService() {
    }

    /**
     * Parameterized constructor that forces an instance of lookUpDao to be provided for the
     * MarketAnalyticsService to function
     *
     * @param lookUpDAO
     */
    public MarketAnalyticsService(LookUpDao lookUpDAO, StockFundamentalsDao stockFundamentalsDao) {
        this.lookUpDAO = lookUpDAO;
        this.stockFundamentalsDao = stockFundamentalsDao;
    }


    public List<StockVO> getAllStocks() {
        return stockFundamentalsDao.getStockFundamentals();
    }

    /**
     * Business method that fetches all Sectors from the database
     *
     * @return
     */
    public List<SectorVO> getAllSectors() {
        return lookUpDAO.getAllSectors();
    }

    /**
     * Business method that fetches single SubSector from the database as per the input provided
     *
     * @return
     */
    public SubSectorVO getSingleSubSector(int subSectorID) {
        return lookUpDAO.getSubSector(subSectorID);
    }

    public List<SubSectorVO> getAllSubSectorss() {
        return lookUpDAO.getAllSubSectors();
    }

    public List<SubSectorVO> getALlSubSectors()
    {

        List<SubSectorVO> subSetors=lookUpDAO.getAllSubSectors();
        Collections.sort(subSetors);
        return subSetors;
    }
    public List<SectorVO> getAllSectorsSort()
    {
        List<SectorVO> allSectorsList=lookUpDAO.getAllSectors();
        Collections.sort(allSectorsList);
        return allSectorsList;
    }

    public List<StockVO> getAllStockFundamentals()
    {
        List<StockVO> allStocks=stockFundamentalsDao.getStockFundamentals();
        Collections.sort(allStocks);
        allStocks.sort(new MarketCapAscComprator());
        allStocks.sort(new MarketCapDescCompratot());
        allStocks.sort(new Comparator<StockVO>() {
            @Override
            public int compare(StockVO o1, StockVO o2) {
                return o1.getMarket_Cap().compareTo(o2.getMarket_Cap());
            }
        });
        return allStocks;
    }

    public List<SubSectorVO> getALLSubSectorNames(){
        List<SubSectorVO> subSectorVOList=lookUpDAO.getAllSubSectors();
        Collections.sort(subSectorVOList,new SubSectorNameComprator());
       return subSectorVOList;
    }






}
