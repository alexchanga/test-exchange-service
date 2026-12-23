package pe.test.exchange.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import pe.test.exchange.domain.exception.InvalidAmountException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

@Entity
@Table(name = "conversion")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Conversion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "original_amount", nullable = false, precision = 19, scale = 4)
    private BigDecimal originalAmount;

    @Column(name = "source_currency", nullable = false, length = 3)
    private String sourceCurrency;

    @Column(name = "target_currency", nullable = false, length = 3)
    private String targetCurrency;

    @Column(name = "exchange_rate", nullable = false, precision = 19, scale = 6)
    private BigDecimal exchangeRate;

    @Column(name = "converted_amount", nullable = false, precision = 19, scale = 2)
    private BigDecimal convertedAmount;

    @Column(name = "operation_date", nullable = false)
    private LocalDateTime operationDate;

    public static Conversion create(BigDecimal amount,
                                    CurrencyCode source,
                                    CurrencyCode target,
                                    BigDecimal rate) {
        if (amount == null || amount.signum() <= 0) {
            throw new InvalidAmountException("El monto debe ser mayor a cero");
        }
        if (rate == null || rate.signum() <= 0) {
            throw new InvalidAmountException("El tipo de cambio debe ser mayor a cero");
        }

        Conversion conversion = new Conversion();
        conversion.originalAmount = amount;
        conversion.sourceCurrency = source.value();
        conversion.targetCurrency = target.value();
        conversion.exchangeRate = rate;
        conversion.convertedAmount = amount.multiply(rate).setScale(2, RoundingMode.HALF_UP);
        conversion.operationDate = LocalDateTime.now();
        return conversion;
    }
}