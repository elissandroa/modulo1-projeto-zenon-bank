package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TransactionIngestor {
    public String fileName;

    public TransactionIngestor(String fileName) {
        this.fileName = fileName;
    }

    public List<Transaction> transactions = new ArrayList<>();


   public List<Transaction> read(){
       Path path = Path.of(fileName);
       try{
           List<String> lines = Files.readAllLines(path);
           return lines.stream()
                   .skip(1)
                   .limit(1000)
                   .map(this::parseTransaction)
                   .toList();

       }catch (Exception ex) {
           throw new RuntimeException("Erro ao ler o arquivo: " + fileName, ex);
       }
   }



    private Transaction parseTransaction(String line) {
        String[] fields = line.split(",");
        int step = Integer.parseInt(fields[0]);
        TransactionType type = TransactionType.valueOf(fields[1].trim().toUpperCase());
        BigDecimal amount = new BigDecimal(fields[2]);
        String nameOrig = fields[3];
        BigDecimal oldBalanceOrig = new BigDecimal(fields[4]);
        BigDecimal newBalanceOrig = new BigDecimal(fields[5]);
        String nameDest = fields[6];
        BigDecimal oldBalanceDest = new BigDecimal(fields[7]);
        BigDecimal newBalanceDest = new BigDecimal(fields[8]);
        Boolean isFraud = Boolean.parseBoolean(fields[9]);
        Boolean isFlaggedFraud = Boolean.parseBoolean(fields[10]);
        var transaction = new Transaction(step, type, amount, new TransactionCustomer(nameOrig, oldBalanceOrig, newBalanceOrig), new TransactionCustomer(nameDest, oldBalanceDest, newBalanceDest), isFraud, isFlaggedFraud);
        transactions.add(transaction);
        return transaction;
       }

       @SuppressWarnings( "unused")
       public List<Transaction> getTransactions() {
       return transactions;
       }

}