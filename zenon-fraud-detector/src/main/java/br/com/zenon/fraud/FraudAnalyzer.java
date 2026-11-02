package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;
import java.util.LongSummaryStatistics;
import java.util.Map;
import java.util.stream.Collectors;

public class FraudAnalyzer {
    public FraudAnalyzer () {

    }
    TransactionIngestor ingest = new TransactionIngestor("data/transactions.csv");
    List<Transaction> transactions = ingest.read(50000).stream().filter(Transaction::isFraud).toList();

    public Long listSize = transactions.stream().filter(Transaction::isFraud).count();
    public List<String> topMaxAmount (int limit) {
        return  transactions.stream()
                .map(Transaction::amount)
                .sorted(Comparator.reverseOrder())
                .limit(limit)
                .map(amount -> amount.setScale(2, RoundingMode.HALF_UP).toPlainString())
                .toList();
    }

    public List<String> topFraudSuspects (int limit) {
        return transactions.stream()
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .map(t -> t.origin().name())
                .distinct()
                .limit(limit)
                .toList();
    }

    BigDecimal totalFrauds = transactions.stream().map(Transaction::amount).reduce(BigDecimal.ZERO, BigDecimal::add);

    Map<TransactionType, Long> fraudCountByType = transactions.stream()
            .collect(Collectors.groupingBy(Transaction::type, Collectors.counting()));

}
