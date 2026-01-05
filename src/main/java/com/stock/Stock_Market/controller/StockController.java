package com.stock.Stock_Market.controller;

import com.stock.Stock_Market.models.Stock;
import com.stock.Stock_Market.models.StockType;
import com.stock.Stock_Market.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stocks")
public class StockController {

    @Autowired
    StockService stockService;

    //get stocks by stock type

    @GetMapping("/type/{stockType}")
    public List<Stock> getStocksBasedOnType(@PathVariable StockType stockType){
        return stockService.getStocksByType(stockType);
    }
    //get stock by custom finder

    @GetMapping(value="abovePrice/price/{price}/lowerData/date/{date}")
    public List<Stock>getStocksAbovePriceAndLowerDate(@PathVariable Double price, @PathVariable String date){
        return stockService.getStocksAbovePriceAndLowerDate(price, date);
    }

    //custom query
    @GetMapping("/cap/{capPercentage}")
    public List<Stock> getAllStocksAboveMarketCap(@PathVariable Double capPercentage) {
        return stockService.getAllStocksAboveMarketCap(capPercentage);
    }


    //enter new stocks
    @PostMapping("/add")
    public String insertStocks(@RequestBody List<Stock> stockList){

        return stockService.addStocks(stockList);
    }

    //PUT
    @PutMapping(value = "/marketcap/{marketcap}/id/{id}")
    public void insertStocks(@PathVariable Double marketcap,@PathVariable Integer id){
        stockService.updateStockMarketCap(marketcap, id);
    }
    //put using custom query:
    @PutMapping(value="/stock/type/id")
    public void updateStockTypeById(@RequestParam StockType stockType, @RequestParam Integer id) {
        stockService.updateStockTypeById(stockType, id);

    }
    //put using Cq : stock, id
    @PutMapping(value = "/stock/{id}")
    public void updateStockById(@PathVariable Integer id, @RequestBody Stock myStock)
    {
        stockService.updateStockById(id,myStock);
    }

    //DELETE
    @DeleteMapping(value = "/ownerCount/{count}")
    public void removeStocksByOwnerCount(@PathVariable  Integer count)

    {
        stockService.deleteStocksBasedOnCount(count);
    }

}
