package com.stock.Stock_Market.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "stocks")
public class Stock {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Integer stockId;
    private String stockName;
    private Double stockPrice;
    private Integer stockOwnerCount;

    @Enumerated(EnumType.STRING)
    private StockType stockType;
    private Double stockMarketCap;
    private LocalDateTime stockBirthTimeStamp;

    public Integer getStockId() {
        return stockId;
    }

    public Stock setStockId(Integer stockId) {
        this.stockId = stockId;
        return this;
    }

    public String getStockName() {
        return stockName;
    }

    public Stock setStockName(String stockName) {
        this.stockName = stockName;
        return this;
    }

    public Double getStockPrice() {
        return stockPrice;
    }

    public Stock setStockPrice(Double stockPrice) {
        this.stockPrice = stockPrice;
        return this;
    }

    public Integer getStockOwnerCount() {
        return stockOwnerCount;
    }

    public Stock setStockOwnerCount(Integer stockOwnerCount) {
        this.stockOwnerCount = stockOwnerCount;
        return this;
    }

    public StockType getStockType() {
        return stockType;
    }

    public Stock setStockType(StockType stockType) {
        this.stockType = stockType;
        return this;
    }

    public Double getStockMarketCap() {
        return stockMarketCap;
    }

    public Stock setStockMarketCap(Double stockMarketCap) {
        this.stockMarketCap = stockMarketCap;
        return this;
    }

    public LocalDateTime getStockBirthTimeStamp() {
        return stockBirthTimeStamp;
    }

    public Stock setStockBirthTimeStamp(LocalDateTime stockBirthTimeStamp) {
        this.stockBirthTimeStamp = stockBirthTimeStamp;
        return this;
    }
}
