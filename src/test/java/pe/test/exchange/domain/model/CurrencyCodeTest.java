package pe.test.exchange.domain.model;

import org.junit.jupiter.api.Test;
import pe.test.exchange.domain.exception.InvalidCurrencyException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CurrencyCodeTest {

    @Test
    void shouldCreateValidCurrency() {
        CurrencyCode currency = CurrencyCode.of("USD");
        assertEquals("USD", currency.value());
    }

    @Test
    void shouldNormalizeToUpperCase() {
        CurrencyCode currency = CurrencyCode.of(" usd ");
        assertEquals("USD", currency.value());
    }

    @Test
    void shouldRejectInvalidCurrency() {
        assertThrows(InvalidCurrencyException.class, () -> CurrencyCode.of("US"));
    }
}