package com.kuami.currencyconversion.dto;

import java.math.BigDecimal;

public class ConversionDTO {

    private String from;
    private String to;
    private Double quantity;
    private BigDecimal conversionRate;
    private BigDecimal convertedValue;

    public ConversionDTO() {

    }

    public ConversionDTO(String from, String to, Double quantity, BigDecimal convertedValue, BigDecimal conversionResult) {
        this.from = from;
        this.to = to;
        this.quantity = quantity;
        this.conversionRate = convertedValue;
        this.convertedValue = conversionResult;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getConvertedValue() {
        return convertedValue;
    }

    public void setConvertedValue(BigDecimal convertedValue) {
        this.convertedValue = convertedValue;
    }

    public BigDecimal getConversionRate() {
        return conversionRate;
    }

    public void setConversionRate(BigDecimal conversionRate) {
        this.conversionRate = conversionRate;
    }
}
