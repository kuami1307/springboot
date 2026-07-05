package com.kuami.currencyconversion.repository;

import com.kuami.currencyconversion.model.CurrencyConversionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CurrencyConversionRepo extends JpaRepository<CurrencyConversionEntity, Long> {
}
