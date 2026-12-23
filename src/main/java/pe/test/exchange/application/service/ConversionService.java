package pe.test.exchange.application.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.test.exchange.application.dto.ConversionRequest;
import pe.test.exchange.application.dto.ConversionResponse;
import pe.test.exchange.application.mapper.ConversionMapper;
import pe.test.exchange.domain.model.Conversion;
import pe.test.exchange.domain.model.CurrencyCode;
import pe.test.exchange.domain.repository.ConversionRepository;
import pe.test.exchange.domain.service.ExchangeRateProvider;

import java.math.BigDecimal;

@Slf4j
@Service
@RequiredArgsConstructor
public class ConversionService {

    private final ExchangeRateProvider exchangeRateProvider;
    private final ConversionRepository conversionRepository;
    private final ConversionMapper conversionMapper;

    @Transactional
    public ConversionResponse convert(ConversionRequest request) {

        CurrencyCode source = CurrencyCode.of(request.monedaOrigen());
        CurrencyCode target = CurrencyCode.of(request.monedaDestino());

        BigDecimal rate = exchangeRateProvider.getRate(source, target);

        Conversion conversion = Conversion.create(request.monto(), source, target, rate);

        Conversion saved = conversionRepository.save(conversion);
        log.info("Conversión registrada id={} {} {} -> {} {}",
                saved.getId(), saved.getOriginalAmount(), saved.getSourceCurrency(),
                saved.getConvertedAmount(), saved.getTargetCurrency());

        return conversionMapper.toResponse(saved);
    }
}
