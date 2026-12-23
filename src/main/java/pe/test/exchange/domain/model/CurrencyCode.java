package pe.test.exchange.domain.model;

import pe.test.exchange.domain.exception.InvalidCurrencyException;

public record CurrencyCode(String value) {

    public CurrencyCode {
        if (value == null || !value.trim().toUpperCase().matches("^[A-Z]{3}$")) {
            throw new InvalidCurrencyException(String.valueOf(value));
        }
        value = value.trim().toUpperCase();
    }

    public static CurrencyCode of(String value) {
        return new CurrencyCode(value);
    }
}