package com.kuami.currencyconversion.controller;

import com.kuami.currencyconversion.dto.ConversionDTO;
import com.kuami.currencyconversion.dto.ExchangeRateResponseDTO;
import com.kuami.currencyconversion.service.ConversionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class CurrencyConverterController {
    private final ConversionService conversionService;

    public CurrencyConverterController(ConversionService conversionService) {
        this.conversionService = conversionService;
    }

    @GetMapping("/currency-conversion/from/{from}/to/{to}/quantity/{quantity}")
    public ResponseEntity<ConversionDTO> currencyConversion(@PathVariable String from, @PathVariable String to, @PathVariable int quantity) {
        Map<String, String> uriVariables = new HashMap<>();
        uriVariables.put("from", from);
        uriVariables.put("to", to);
        uriVariables.put("quantity", String.valueOf(quantity));

        ConversionDTO conversionDTO = conversionService.getConversionData(uriVariables);
        return new ResponseEntity<>(conversionDTO, HttpStatus.OK);
    }

    @GetMapping("/currency-conversion/history")
    public ResponseEntity<List<ConversionDTO>> getHistory() {
        List<ConversionDTO> list = conversionService.getHistory();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/currency-conversion/list")
    public ResponseEntity<Map<String, BigDecimal>> getRateList() {
        ExchangeRateResponseDTO dto = conversionService.getList();
        return new ResponseEntity<>(dto.getCurrencyList(), HttpStatus.OK);
    }

}
