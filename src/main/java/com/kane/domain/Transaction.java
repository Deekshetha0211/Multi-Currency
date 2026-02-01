package com.kane.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Currency;

public record Transaction(
        LocalDate date,
        String ticker,
        TransactionType type,
        BigDecimal quantity,
        BigDecimal localPrice,
        Currency currency
) {}
