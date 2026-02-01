package com.kane.domain;

public record SkippedTransaction(Transaction tx, SkipReason reason, String message) {}
