package com.stock.Stock_Market.repository;

import com.stock.Stock_Market.models.Stock;
import com.stock.Stock_Market.models.StockType;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@EnableJpaRepositories
@Repository
public interface StockRepository extends CrudRepository<Stock,Integer> {

    List<Stock> findByStockType(StockType stockType);
    List<Stock> findByStockPriceGreaterThanAndStockBirthTimeStampLessThanOrderByStockName(Double price, LocalDateTime date);

    List<Stock> findByStockPriceGreaterThanAndStockBirthTimeStampLessThan(Double price, LocalDateTime myDate);
  //  List<Stock> findBy();

    @Query(value ="select * from STOCK where STCK_MARKET_CAP > : capPercentage",nativeQuery = true)
    List<Stock> getAllStocksAboveMarketCap(Double capPercentage);

    //update using custom query

    @Modifying
    @Transactional
    @Query(value="update STOCK set STCK_MARKET_CAP = :marketcap where STOCK_ID = :id", nativeQuery = true)
    void updateStockMarketCapById( Double marketcap, Integer id);

    @Modifying
    @Query(value = "Delete from Stock where Stock_owner_count <= :clientCount" , nativeQuery = true)
    void deleteStocksBasedOnCount(Integer clientCount);


    @Modifying
    @Query(value = "update stock set STOCK_TYPE = :myType where Stock_id = :id", nativeQuery = true)
    void modifyStockTypeById( String myType,Integer id);


    @Modifying
    @Query(value = "update stock set stock_id = :stockId, stock_name = :stockName, stock_price= :stockPrice, stock_Birth_Time_Stamp =:stockBirthTimeStamp where stock_id = :id",nativeQuery = true)
    void updateStockById(Integer id, Integer stockId, String stockName, Double stockPrice, LocalDateTime stockBirthTimeStamp);



}