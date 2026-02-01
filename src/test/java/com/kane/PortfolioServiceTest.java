package com.kane;

import com.kane.domain.Transaction;
import com.kane.domain.TransactionType;
import com.kane.repository.ExchangeRateRepository;
import com.kane.service.PortfolioService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Currency;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PortfolioServiceTest {

    @Test
    void usdBuyAndSell_updatesSharesAndNetUsd() {
        var fxRepo = new ExchangeRateRepository();
        var service = new PortfolioService(fxRepo);

        var txs = List.of(
                new Transaction(LocalDate.parse("2026-01-27"), "AAPL", TransactionType.BUY,
                        new BigDecimal("10"), new BigDecimal("150.00"), Currency.getInstance("USD")),
                new Transaction(LocalDate.parse("2026-01-27"), "AAPL", TransactionType.SELL,
                        new BigDecimal("2"), new BigDecimal("155.00"), Currency.getInstance("USD"))
        );

        var portfolio = service.process(txs);

        assertTrue(portfolio.containsKey("AAPL"));
        var pos = portfolio.get("AAPL");

        assertEquals(0, pos.getShares().compareTo(new BigDecimal("8")));
        assertEquals(0, pos.getNetUsdInvestment().compareTo(new BigDecimal("1190.00")));
    }

    @Test
    void eurBuy_usesHistoricalFxRate() {
        var fxRepo = new ExchangeRateRepository();
        var service = new PortfolioService(fxRepo);

        var txs = List.of(new Transaction(LocalDate.parse("2026-01-27"), "SAP", TransactionType.BUY,
                        new BigDecimal("3"), new BigDecimal("100.00"), Currency.getInstance("EUR"))
        );

        var portfolio = service.process(txs);

        assertTrue(portfolio.containsKey("SAP"));
        var pos = portfolio.get("SAP");

        assertEquals(0, pos.getShares().compareTo(new BigDecimal("3")));
        assertEquals(0, pos.getNetUsdInvestment().compareTo(new BigDecimal("330.00")));
    }

    @Test
    void missingFxRate_skipsTransaction_andDoesNotCreatePosition() {
        var fxRepo = new ExchangeRateRepository(); // only has rates for 2026-01-27
        var service = new PortfolioService(fxRepo);

        var txs = List.of(new Transaction(LocalDate.parse("2026-01-28"), "SAP", TransactionType.BUY,
                        new BigDecimal("3"), new BigDecimal("100.00"), Currency.getInstance("EUR"))
        );

        var portfolio = service.process(txs);
        assertFalse(portfolio.containsKey("SAP"));
    }

    @Test
    void shortSell_isSkipped_andDoesNotCreatePosition() {
        var fxRepo = new ExchangeRateRepository();
        var service = new PortfolioService(fxRepo);

        var txs = List.of(new Transaction(LocalDate.parse("2026-01-27"), "TSLA", TransactionType.SELL,
                        new BigDecimal("5"), new BigDecimal("200.00"), Currency.getInstance("USD"))
        );

        var portfolio = service.process(txs);
        assertFalse(portfolio.containsKey("TSLA"));
    }

}
