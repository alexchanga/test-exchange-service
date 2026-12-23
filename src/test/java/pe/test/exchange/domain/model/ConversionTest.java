package pe.test.exchange.domain.model;

import org.junit.jupiter.api.Test;
import pe.test.exchange.domain.exception.InvalidAmountException;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ConversionTest {

    @Test
    void shouldCalculateConvertedAmount() {
        Conversion conversion = Conversion.create(
        new BigDecimal("100"), CurrencyCode.of("USD"), CurrencyCode.of("PEN"), new BigDecimal("3.70"));

        assertEquals(new BigDecimal("370.00"), conversion.getConvertedAmount());
        assertEquals("USD", conversion.getSourceCurrency());
        assertEquals("PEN", conversion.getTargetCurrency());
    }

    @Test
    void shouldRejectNegativeAmount() {
        assertThrows(InvalidAmountException.class, () -> Conversion.create(
        new BigDecimal("-100"), CurrencyCode.of("USD"), CurrencyCode.of("PEN"), new BigDecimal("3.70")));
    }
}