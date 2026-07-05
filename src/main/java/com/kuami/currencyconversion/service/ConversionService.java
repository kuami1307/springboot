package com.kuami.currencyconversion.service;

import com.kuami.currencyconversion.dto.ConversionDTO;
import com.kuami.currencyconversion.dto.ExchangeRateResponseDTO;
import com.kuami.currencyconversion.exception.ResourceNotFoundException;
import com.kuami.currencyconversion.mapper.CurrencyMapper;
import com.kuami.currencyconversion.model.CurrencyConversionEntity;
import com.kuami.currencyconversion.repository.CurrencyConversionRepo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ConversionService {

    private final RestClient restClient;
    private final ObjectMapper objectMapper;
    private final CurrencyConversionRepo repo;
    private final CurrencyMapper mapper;

    @Value("${api.key}")
    private String apiKey;

    @Value("${api.url}")
    private String baseUrl;

    public ConversionService(RestClient restClient, ObjectMapper objectMapper, CurrencyConversionRepo repo, CurrencyMapper mapper) {
        this.restClient = restClient;
        this.objectMapper = objectMapper;
        this.repo = repo;
        this.mapper = mapper;
    }

    public ConversionDTO getConversionData(Map<String, String> uriVariables) {

        String dynamicUri = baseUrl + "/" + apiKey + "/pair/{from}/{to}/{quantity}";

        ExchangeRateResponseDTO exchangeRateResponseDTO = restClient.get()
                .uri(dynamicUri, uriVariables)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (request, response) -> {
                    // Read the raw input stream using ObjectMapper
                    Map errorBody = objectMapper.readValue(
                            response.getBody(),
                            Map.class
                    );

                    String errorType = "Unknown Error";
                    if (errorBody != null && errorBody.containsKey("error-type")) {
                        errorType = (String) errorBody.get("error-type");
                    }

                    throw new ResourceNotFoundException("Exchange rate API error: " + errorType);
                })
                .body(ExchangeRateResponseDTO.class);

        ConversionDTO dto = new ConversionDTO(exchangeRateResponseDTO.getBaseCode(), exchangeRateResponseDTO.getTargetCode(), Double.parseDouble(uriVariables.get("quantity")), exchangeRateResponseDTO.getConversionRate(), exchangeRateResponseDTO.getConversionResult());
        CurrencyConversionEntity entity = mapper.toEntity(dto);
        repo.save(entity);
        return dto;
    }

    public List<ConversionDTO> getHistory() {
        List<CurrencyConversionEntity> entityList = repo.findAll();
        List<ConversionDTO> dtoList = new ArrayList<>();
        for (CurrencyConversionEntity entity : entityList) {
            dtoList.add(mapper.toDto(entity));
        }
        return dtoList;
    }

    public ExchangeRateResponseDTO getList() {
        String url = baseUrl + "/" + apiKey + "/latest/USD";

        return restClient.get()
                .uri(url)
                .retrieve()
                .body(ExchangeRateResponseDTO.class);
    }
}
