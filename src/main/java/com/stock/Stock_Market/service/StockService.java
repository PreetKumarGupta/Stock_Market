package com.stock.Stock_Market.service;

import com.stock.Stock_Market.models.Stock;
import com.stock.Stock_Market.models.StockType;
import com.stock.Stock_Market.repository.StockRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class StockService {

    @Autowired
    StockRepository stockRepository;
    @Autowired
    JdbcTemplate jdbcTemplate;

    //customer finder
    public List<Stock> getStocksByType(StockType stockType) {
        return stockRepository.findByStockType(stockType);
    }

    public String addStocks(List<Stock> stockList) {
        Iterable<Stock> list = stockRepository.saveAll(stockList);
        if (list != null) {
            return "Added list of Stocks successfully..";
        } else {
            return "Failed to add Stocks..";
        }
    }

    public List<Stock> getStocksAbovePriceAndLowerDate(Double price, String date) {
        LocalDateTime myDate = LocalDateTime.parse(date);
        return stockRepository.findByStockPriceGreaterThanAndStockBirthTimeStampLessThan(price, myDate);
    }

    public List<Stock> getAllStocksAboveMarketCap(Double capPercentage) {
        return stockRepository.getAllStocksAboveMarketCap(capPercentage);
    }

    @Transactional
    public void updateStockMarketCap(Double marketcap, Integer id) {
        stockRepository.updateStockMarketCapById(marketcap, id);
    }

    @Transactional
    public void deleteStocksBasedOnCount(Integer ownerCount) {

        String SQL = "Delete from Stock where stock_owner_count =?";
        jdbcTemplate.update(SQL, ownerCount);
    }

    @Transactional
    public void updateStockTypeById(StockType stockType, Integer id){
        String enumValue = stockType.name();
        stockRepository.modifyStockTypeById(enumValue, id);
    }

    @Transactional
    public void updateStockById(Integer id, Stock myStock){
        stockRepository.updateStockById(id,myStock.getStockId(),myStock.getStockName(),myStock.getStockPrice(),myStock.getStockBirthTimeStamp());

    }

}