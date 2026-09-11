package br.com.zenon.fraud;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class Main {
    void main() throws IOException {
        Transaction t1 = new Transaction(1, TransactionType.PAYMENT, new BigDecimal("9839.64"), new TransactionCustomer("C1231006815", new BigDecimal("170136.0"), new BigDecimal("160296.36")), new TransactionCustomer("M1979787155", new BigDecimal("0.0"), new BigDecimal("0.0")), false, false);
        Transaction t2 = new Transaction(743, TransactionType.CASH_OUT, new BigDecimal("850002.52"), new TransactionCustomer("C1280323807", new BigDecimal("850002.52"), new BigDecimal("0.0")), new TransactionCustomer("C873221189", new BigDecimal("6510099.11"), new BigDecimal("7360101.63")), true, false);

        IO.println(t1);
        IO.println("---------------------------------------------");
        IO.println(t2);
        IO.println("---------------------------------------------");
        TransactionIngestor ingest = new TransactionIngestor("data/transactions.csv");
        List<Transaction> transactions = ingest.read();
        IO.println("Quantidade de registros importados: " + transactions.size());
        transactions.stream().limit(10).forEach(IO::println);

        IO.println("---------------------------------------------");

        TransactionIngestor badList = new TransactionIngestor("data/paysim_with_bad_data.csv");
        List<Transaction> badTransactions = badList.read();
        IO.println("Quantidade de registros importados: " + badTransactions.size());
        badTransactions.forEach(IO::println);
    }
}
