package pe.test.exchange.domain.service;

import pe.test.exchange.domain.model.CurrencyCode;

import java.math.BigDecimal;

public interface ExchangeRateProvider {
    BigDecimal getRate(CurrencyCode source, CurrencyCode target);
}