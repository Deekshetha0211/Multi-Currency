package com.kane.service;

import com.kane.domain.Position;
import com.kane.domain.Transaction;
import com.kane.domain.TransactionType;
import com.kane.repository.ExchangeRateRepository;
import com.kane.validation.TransactionValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class PortfolioService {

    private static final Logger log = LoggerFactory.getLogger(PortfolioService.class);
    private static final String USD = "USD";

    private final ExchangeRateRepository exchangeRateRepository;
    private final TransactionValidator validator = new TransactionValidator();

    public PortfolioService(ExchangeRateRepository exchangeRateRepository) {
        this.exchangeRateRepository = exchangeRateRepository;
    }

    public Map<String, Position> process(Iterable<Transaction> transactions) {
        Map<String, Position> portfolio = new HashMap<>();

        if (transactions == null) {
            log.warn("Transactions input is null; returning empty portfolio.");
            return portfolio;
        }

        for (Transaction tx : transactions) {

            var validation = validator.validate(tx);
            if (!validation.ok()) {
                log.warn("Skipping invalid transaction: reason={} tx={}", validation.reason(), tx);
                continue;
            }

            BigDecimal rate = USD.equals(tx.currency().getCurrencyCode())
                    ? BigDecimal.ONE
                    : exchangeRateRepository.findRate(tx.date(), tx.currency()).orElse(null);

            if (rate == null) {
                log.error("Skipping tx due to missing FX rate: date={} currency={} ticker={}",
                        tx.date(), tx.currency(), tx.ticker());
                continue;
            }

            BigDecimal usdAmount = tx.quantity()
                    .multiply(tx.localPrice())
                    .multiply(rate);

            if (tx.type() == TransactionType.BUY) {
                Position position = portfolio.computeIfAbsent(tx.ticker(), t -> new Position());
                position.buy(tx.quantity(), usdAmount);

            } else {
                Position position = portfolio.get(tx.ticker());

                if (position == null || position.getShares().compareTo(tx.quantity()) < 0) {
                    log.warn("Skipping short-sell attempt: ticker={} held={} attemptedSell={}",
                            tx.ticker(),
                            position == null ? BigDecimal.ZERO : position.getShares(),
                            tx.quantity());
                    continue;
                }

                position.sell(tx.quantity(), usdAmount);
            }
        }

        return portfolio;
    }
}
