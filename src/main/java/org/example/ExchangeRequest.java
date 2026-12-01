package org.example;

public record ExchangeRequest (
    String fromCurrency,
    String toCurrency,
    long amount
){}
