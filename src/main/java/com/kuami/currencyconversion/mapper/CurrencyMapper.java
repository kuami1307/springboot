package com.kuami.currencyconversion.mapper;

import com.kuami.currencyconversion.dto.ConversionDTO;
import com.kuami.currencyconversion.model.CurrencyConversionEntity;
import org.springframework.stereotype.Component;

@Component
public class CurrencyMapper {

    public ConversionDTO toDto(CurrencyConversionEntity entity) {
        if (entity == null) {
            return null;
        }

        ConversionDTO dto = new ConversionDTO();
        dto.setFrom(entity.getFromCurr());
        dto.setTo(entity.getToCurr());
        dto.setQuantity(entity.getQuantity());
        dto.setConversionRate(entity.getConversionRate());
        dto.setConvertedValue(entity.getExchangeValue());
        return dto;
    }

    public CurrencyConversionEntity toEntity(ConversionDTO dto) {
        if (dto == null) {
            return null;
        }

        CurrencyConversionEntity entity = new CurrencyConversionEntity();
        entity.setFromCurr(dto.getFrom());
        entity.setToCurr(dto.getTo());
        entity.setConversionRate(dto.getConversionRate());
        entity.setExchangeValue(dto.getConversionRate());
        entity.setQuantity(dto.getQuantity());

        return entity;
    }
}
