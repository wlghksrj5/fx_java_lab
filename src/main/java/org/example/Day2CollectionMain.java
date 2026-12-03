package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day2CollectionMain {
    public static void main(String[] args) {
        List<Remittance> remittances = List.of(
                new Remittance("TX001", "김민수", "USD", 1_500L),
                new Remittance("TX002", "이서연", "JPY", 120_000L),
                new Remittance("TX003", "김민수", "EUR", 800L),
                new Remittance("TX004", "박지훈", "USD", 2_300L),
                new Remittance("TX005", "최유진", "KRW", 3_500_000L),
                new Remittance("TX006", "이서연", "USD", 950L),
                new Remittance("TX007", "김민수", "JPY", 85_000L),
                new Remittance("TX008", "정현우", "EUR", 1_200L),
                new Remittance("TX009", "박지훈", "KRW", 1_800_000L),
                new Remittance("TX010", "이서연", "EUR", 600L)
        );

        Map<String, Long> totalByCurrency = new HashMap<>();
        for (Remittance re :remittances) {
            totalByCurrency.merge(re.currency(), re.amount(), Long::sum);
        }

        System.out.println("통화별 총 송금액");
        totalByCurrency.forEach((currency, total) ->
                System.out.printf("%s : %,d%n", currency, total)
        );

        long gbpTotal = totalByCurrency.getOrDefault("GBP", 0L);
        System.out.println("미등록 통화(GBP) 조회 결과 : " + gbpTotal);

        Map<String, List<Remittance>> remittancesBySender = new HashMap<>();
        for (Remittance r : remittances) {
            remittancesBySender
                    .computeIfAbsent(r.sender(), key -> new ArrayList<>())
                    .add(r);
        }

        System.out.println("\n=== [2] 송금자별 송금 건수 및 내역 (computeIfAbsent) ===");
        remittancesBySender.forEach((sender, list) ->
                System.out.printf("%s (%d건) -> %s%n", sender, list.size(), list)
        );

        System.out.println("\n=== [3] 불변 컬렉션 수정 예외 검증 ===");
        try {
            remittances.add(new Remittance("TX011", "테스트", "USD", 100L));
        } catch (UnsupportedOperationException e) {
            System.out.println("예외 정상 발생: " + e.getClass().getName());
            System.out.println("원인: List.of()로 생성된 불변 리스트는 요소를 추가/삭제할 수 없습니다.");
        }


    }
}
