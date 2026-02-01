package com.kane.repository;

import com.kane.domain.ExchangeRateKey;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Currency;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class ExchangeRateRepository {

    private final Map<ExchangeRateKey, BigDecimal> rates = new HashMap<>();

    public ExchangeRateRepository() {
        rates.put(new ExchangeRateKey(LocalDate.parse("2026-01-27"), Currency.getInstance("EUR")),
                new BigDecimal("1.10"));
        rates.put(new ExchangeRateKey(LocalDate.parse("2026-01-27"), Currency.getInstance("GBP")),
                new BigDecimal("1.30"));
        rates.put(new ExchangeRateKey(LocalDate.parse("2026-01-27"), Currency.getInstance("JPY")),
                new BigDecimal("0.009"));
    }

    public Optional<BigDecimal> findRate(LocalDate date, Currency currency) {
        return Optional.ofNullable(rates.get(new ExchangeRateKey(date, currency)));
    }
}
