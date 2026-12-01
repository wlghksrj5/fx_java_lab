package org.example;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        // record 생성
        ExchangeRequest req1 = new ExchangeRequest("KRW", "USD", 1_000_000L);
        ExchangeRequest req2 = new ExchangeRequest("KRW", "USD", 1_000_000L);
        SwiftSummary swift = new SwiftSummary("MT103", "NACFKRSEXXX", "CHASUS33XXX");

        // 로그
        System.out.println("req1 = " + req1);
        System.out.println("값 동등성 = " + req1.equals(req2));
        System.out.println("참조 동일성 (==): " + (req1 == req2));

        String currencyInfo = getCurrencyInfo(req1.toCurrency());

        String receipt = """
                ======================================
                        [FX EXCHANGE RECEIPT]
                ======================================
                전문 유형 : %s
                송신 BIC  : %s
                수신 BIC  : %s
                --------------------------------------
                환전 통화 : %s -> %s (%s)
                요청 금액 : %,d %s
                ======================================
                """.formatted(
                swift.msgType(),
                swift.senderBic(),
                swift.receiverBic(),
                req1.fromCurrency(),
                req1.toCurrency(),
                currencyInfo,
                req1.amount(),
                req1.fromCurrency()
        );

        System.out.println(receipt);
    }

    private static String getCurrencyInfo(String currencyCode) {
        return switch (currencyCode) {
            case "USD" -> "미국 / 기본 단위 1달러";
            case "JPY" -> "일본 / 기본 단위 100엔";
            case "EUR" -> "유럽연합 / 기본 단위 1유로";
            case "KRW" -> "대한민국 / 기본 단위 1원";
            default -> throw new IllegalArgumentException("지원하지 않는 통화코드: " + currencyCode);
        };
    }
}