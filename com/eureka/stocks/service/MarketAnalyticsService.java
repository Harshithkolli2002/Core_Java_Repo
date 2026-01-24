package com.eureka.stocks.service;

import com.eureka.stocks.VO.SectorVO;
import com.eureka.stocks.VO.StockPriceHistrory;
import com.eureka.stocks.VO.StockVO;
import com.eureka.stocks.VO.SubSectorVO;
import com.eureka.stocks.dao.LookUpDao;
import com.eureka.stocks.dao.StockFundamentalsDao;
import com.eureka.stocks.dao.StockPriceHistoryDao;
import com.eureka.stocks.sorting.MarketCapAscComprator;
import com.eureka.stocks.sorting.MarketCapDescCompratot;
import com.eureka.stocks.sorting.SubSectorNameComprator;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class MarketAnalyticsService {

    private LookUpDao lookUpDAO;
    private StockFundamentalsDao stockFundamentalsDao;
    private StockPriceHistoryDao stockPriceHistoryDao;

    private MarketAnalyticsService() {
    }

    public MarketAnalyticsService(
            LookUpDao lookUpDAO,
            StockFundamentalsDao stockFundamentalsDao,
            StockPriceHistoryDao stockPriceHistoryDao) {

        this.lookUpDAO = lookUpDAO;
        this.stockFundamentalsDao = stockFundamentalsDao;
        this.stockPriceHistoryDao = stockPriceHistoryDao;
    }

    public List<StockVO> getAllStocks() {
        return stockFundamentalsDao.getStockFundamentals();
    }

    public List<SectorVO> getAllSectors() {
        return lookUpDAO.getAllSectors();
    }

    public SubSectorVO getSingleSubSector(int subSectorID) {
        return lookUpDAO.getSubSector(subSectorID);
    }

    public List<SubSectorVO> getAllSubSectorss() {
        return lookUpDAO.getAllSubSectors();
    }

    public List<SubSectorVO> getALlSubSectors() {
        List<SubSectorVO> subSectors = lookUpDAO.getAllSubSectors();
        Collections.sort(subSectors);
        return subSectors;
    }

    public List<SectorVO> getAllSectorsSort() {
        List<SectorVO> sectors = lookUpDAO.getAllSectors();
        Collections.sort(sectors);
        return sectors;
    }

    public List<StockVO> getAllStockFundamentals() {
        List<StockVO> allStocks = stockFundamentalsDao.getStockFundamentals();

        allStocks.sort(Comparator.comparing(StockVO::getMarket_Cap));
        allStocks.sort(new MarketCapAscComprator());
        allStocks.sort(new MarketCapDescCompratot());

        return allStocks;
    }

    public List<SubSectorVO> getALLSubSectorNames() {
        List<SubSectorVO> subSectors = lookUpDAO.getAllSubSectors();

        subSectors.sort(
                Comparator.comparing(SubSectorVO::getSubSectorName)
                        .thenComparing(SubSectorVO::getSectorID)
        );

        return subSectors;
    }

    public List<StockPriceHistrory> getALlDatesLooking(
            String tickerSymbol,
            LocalDate fromDate,
            LocalDate toDate) {

        List<StockPriceHistrory> allDates =
                stockPriceHistoryDao.StockPricehistoryDao(tickerSymbol, fromDate, toDate);

        allDates.sort(
                Comparator.comparing(StockPriceHistrory::getClosePrice).reversed()
                        .thenComparing(StockPriceHistrory::getHighPrice)
                        .thenComparing(StockPriceHistrory::getTradingDate).reversed()
        );

        return allDates;
    }

    public void dealingWithHealthCareStocks() {

        List<StockVO> stockList = stockFundamentalsDao.getStockFundamentals();

        List<StockVO> healthCareStocks = stockList.stream()
                .filter(stock -> stock.getSector_Id() == 34)
                .collect(Collectors.toList());

        System.out.println("Health care list size is " + healthCareStocks.size());

        long count = healthCareStocks.size();
        System.out.println("Number of Health Care Stocks " + count);

        String tickers = healthCareStocks.stream()
                .map(StockVO::getTicker_Symbol)
                .collect(Collectors.joining(","));

        System.out.println("ALL tickers in String is " + tickers);

        healthCareStocks.stream()
                .map(StockVO::getMarket_Cap)
                .reduce(BigDecimal::add)
                .ifPresent(sum ->
                        System.out.println("Total mkt cap of health stocks is " + sum)
                );
    }

    public void calculateSmallCapsMktCapTotal() {

        List<StockVO> allStocks = stockFundamentalsDao.getStockFundamentals();

        allStocks.stream()
                .filter(stock ->
                        stock.getMarket_Cap().compareTo(new BigDecimal("250000000")) > 0 &&
                                stock.getMarket_Cap().compareTo(new BigDecimal("2000000000")) < 0
                )
                .map(StockVO::getMarket_Cap)
                .reduce(BigDecimal::add)
                .ifPresent(sum ->
                        System.out.println("Total Market cap of Small Caps is " + sum)
                );
    }

    public void getAverageMKtCapBySubSector() {

        List<StockVO> allStocks = stockFundamentalsDao.getStockFundamentals();
        List<SubSectorVO> allSubSectors = lookUpDAO.getAllSubSectors();

        Map<Integer, String> subSectorLookup =
                allSubSectors.stream()
                        .collect(Collectors.toMap(
                                SubSectorVO::getSubSectorID,
                                SubSectorVO::getSubSectorName
                        ));

        Map<Integer, List<StockVO>> stocksBySubSector =
                allStocks.stream()
                        .collect(Collectors.groupingBy(StockVO::getSubsector_Id));

        Map<String, BigDecimal> result = new HashMap<>();

        stocksBySubSector.forEach((subSectorId, stocks) ->
                stocks.stream()
                        .map(StockVO::getMarket_Cap)
                        .reduce(BigDecimal::add)
                        .ifPresent(sum ->
                                result.put(subSectorLookup.get(subSectorId), sum)
                        )
        );

        System.out.println(result);
    }

    public void numberOfStocksBySector() {

        List<StockVO> allStocks = stockFundamentalsDao.getStockFundamentals();
        List<SectorVO> allSectors = lookUpDAO.getAllSectors();

        Map<Integer, String> sectorLookup =
                allSectors.stream()
                        .collect(Collectors.toMap(
                                SectorVO::getSectorID,
                                SectorVO::getSectorName
                        ));

        Map<Integer, List<StockVO>> stocksBySector =
                allStocks.stream()
                        .collect(Collectors.groupingBy(StockVO::getSector_Id));

        Map<String, Integer> result = new TreeMap<>();

        stocksBySector.forEach((sectorId, stocks) ->
                result.put(sectorLookup.get(sectorId), stocks.size())
        );

        System.out.println(result);
    }
}
