package com.kane.repository;

import com.kane.domain.Transaction;
import com.kane.domain.TransactionType;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Currency;
import java.util.List;

@Repository
public class TransactionRepository {

    public List<Transaction> loadSampleTransactions() {
        return List.of(
                new Transaction(LocalDate.parse("2026-01-27"), "AAPL", TransactionType.BUY,
                        new BigDecimal("10"), new BigDecimal("150.00"), Currency.getInstance("USD")),
                new Transaction(LocalDate.parse("2026-01-27"), "AAPL", TransactionType.SELL,
                        new BigDecimal("2"), new BigDecimal("155.00"), Currency.getInstance("USD")),
                new Transaction(LocalDate.parse("2026-01-27"), "SAP", TransactionType.BUY,
                        new BigDecimal("3"), new BigDecimal("100.00"), Currency.getInstance("EUR"))
        );
    }
}
