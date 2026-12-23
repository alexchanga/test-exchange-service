package pe.test.exchange.infrastructure.external;

import feign.FeignException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import pe.test.exchange.domain.exception.ExchangeRateUnavailableException;
import pe.test.exchange.domain.exception.InvalidCurrencyException;
import pe.test.exchange.domain.model.CurrencyCode;
import pe.test.exchange.domain.service.ExchangeRateProvider;
import pe.test.exchange.infrastructure.external.dto.ExchangeRateApiResponse;
import java.math.BigDecimal;

@Slf4j
@Component
public class ExchangeRateApiAdapter implements ExchangeRateProvider {

    private static final String UNSUPPORTED_CODE = "unsupported-code";

    private final ExchangeRateApiClient client;
    private final String apiKey;

    public ExchangeRateApiAdapter(ExchangeRateApiClient client, @Value("${exchange-rate.api.key}") String apiKey) {
        this.client = client;
        this.apiKey = apiKey;
    }

    @Override
    public BigDecimal getRate(CurrencyCode source, CurrencyCode target) {
        ExchangeRateApiResponse response = callApi(source);

        if (response == null) {
            throw new ExchangeRateUnavailableException("Respuesta vacía del servicio de tipo de cambio");
        }

        if (!response.isSuccess()) {
            if (UNSUPPORTED_CODE.equals(response.errorType())) {
                throw new InvalidCurrencyException(source.value());
            }
            log.error("Error de la API de tipo de cambio: {}", response.errorType());
            throw new ExchangeRateUnavailableException("El servicio de tipo de cambio respondió con error");
        }

        if (response.conversionRates() == null || !response.conversionRates().containsKey(target.value())) {
            throw new InvalidCurrencyException(target.value());
        }

        return response.conversionRates().get(target.value());
    }

    private ExchangeRateApiResponse callApi(CurrencyCode source) {
        try {
            return client.getLatestRates(apiKey, source.value());
        } catch (FeignException.NotFound e) {

            throw new InvalidCurrencyException(source.value());
        } catch (FeignException e) {
            log.error("Fallo al llamar a la API de tipo de cambio. status={}", e.status(), e);
            throw new ExchangeRateUnavailableException("Servicio de tipo de cambio no disponible");
        }
    }
}