package com.kane.validation;

import com.kane.domain.Transaction;

import java.math.BigDecimal;

public final class TransactionValidator {

    public ValidationResult validate(Transaction tx) {
        if (tx == null) return ValidationResult.invalid("Transaction is null");

        if (tx.date() == null) return ValidationResult.invalid("date is null");
        if (tx.currency() == null) return ValidationResult.invalid("currency is null");
        if (tx.type() == null) return ValidationResult.invalid("type is null");

        if (tx.ticker() == null || tx.ticker().isBlank())
            return ValidationResult.invalid("ticker is blank");

        if (tx.quantity() == null) return ValidationResult.invalid("quantity is null");
        if (tx.localPrice() == null) return ValidationResult.invalid("localPrice is null");

        if (tx.quantity().compareTo(BigDecimal.ZERO) <= 0)
            return ValidationResult.invalid("quantity must be > 0");

        if (tx.localPrice().compareTo(BigDecimal.ZERO) <= 0)
            return ValidationResult.invalid("localPrice must be > 0");

        return ValidationResult.valid();
    }

    public record ValidationResult(boolean ok, String reason) {
        public static ValidationResult valid() { return new ValidationResult(true, ""); }
        public static ValidationResult invalid(String reason) { return new ValidationResult(false, reason); }
    }
}
