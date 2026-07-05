package com.kuami.currencyconversion.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class CurrencyConversionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String fromCurr;
    private String toCurr;
    private Double quantity;
    private BigDecimal conversionRate;
    private BigDecimal exchangeValue;
    @CreationTimestamp
    private LocalDateTime createdDate;

    public CurrencyConversionEntity() {

    }

    public CurrencyConversionEntity(String from, String to, Double quantity, BigDecimal conversionRate, BigDecimal exchangeValue) {
        this.fromCurr = from;
        this.toCurr = to;
        this.quantity = quantity;
        this.conversionRate = conversionRate;
        this.exchangeValue = exchangeValue;
    }

    public String getFromCurr() {
        return fromCurr;
    }

    public void setFromCurr(String fromCurr) {
        this.fromCurr = fromCurr;
    }

    public String getToCurr() {
        return toCurr;
    }

    public void setToCurr(String toCurr) {
        this.toCurr = toCurr;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getConversionRate() {
        return conversionRate;
    }

    public void setConversionRate(BigDecimal conversionRate) {
        this.conversionRate = conversionRate;
    }

    public BigDecimal getExchangeValue() {
        return exchangeValue;
    }

    public void setExchangeValue(BigDecimal exchangeValue) {
        this.exchangeValue = exchangeValue;
    }
}
