package org.example;

public record Remittance(
        String txId,
        String sender,
        String currency,
        long amount
){}
