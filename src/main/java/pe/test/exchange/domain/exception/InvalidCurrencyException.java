package pe.test.exchange.domain.exception;

public class InvalidCurrencyException extends DomainException {
    public InvalidCurrencyException(String currency) {
        super("Moneda inválida o no soportada: " + currency);
    }
}
