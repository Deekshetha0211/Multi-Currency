package com.kane.domain;

import java.time.LocalDate;
import java.util.Currency;

public record ExchangeRateKey(LocalDate date, Currency currency) {}
