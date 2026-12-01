package org.example;

public record SwiftSummary(
        String msgType,
        String senderBic,
        String receiverBic
) {}
