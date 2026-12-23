# Exchange Service

Microservicio de conversión de monedas con Spring Boot. Consulta el tipo de cambio en
ExchangeRate-API y registra cada conversión en una base de datos H2.

## Requisitos

- JDK 17
- API key de ExchangeRate-API

## Configuración

La API key se lee de la variable de entorno `EXCHANGE_API_KEY`.

## Ejecución

**IntelliJ IDEA:** Run → Edit Configurations → Environment variables →
`EXCHANGE_API_KEY=tu_api_key`, y ejecutar `ExchangeServiceApplication`.

La aplicación levanta en `http://localhost:8080`.

## Ejemplo

**`POST /api/conversion`**

Request:
```json
{
  "monto": 100,
  "monedaOrigen": "USD",
  "monedaDestino": "PEN"
}
```

Response `200 OK`:
```json
{
  "monto": 100,
  "montoConvertido": 370.00,
  "monedaOrigen": "USD",
  "monedaDestino": "PEN",
  "tipoCambio": 3.70
}
```
