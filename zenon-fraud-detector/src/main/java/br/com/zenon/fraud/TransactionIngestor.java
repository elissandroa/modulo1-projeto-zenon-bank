package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
                   .filter(Optional::isPresent)
                   .map(Optional::get)
                   .toList();

       }catch (Exception ex) {
           throw new RuntimeException("Erro ao ler o arquivo: " + fileName, ex);
       }
   }


    private Optional<Transaction> parseTransaction(String line) {
        try {
       String[] fields = line.split(",");
       if(fields[0].isEmpty() || fields[0].isBlank() || fields[0].equals("null")){
           throw new IllegalArgumentException("Step must be a positive integer: " + fields[0]);
       }
        int step = Integer.parseInt(fields[0]);
            if (step < 1 ){
                throw new IllegalArgumentException("Step must be a positive integer: " + fields[0]);
            }

        TransactionType type = TransactionType.valueOf(fields[1].trim().toUpperCase());
        if(fields[2].isEmpty() || fields[2].isBlank() || fields[2].equals("null")){
            throw new NumberFormatException("" + fields[2]);
        }

        BigDecimal amount = new BigDecimal(fields[2]);
        if(amount.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Amount must be a positive number: " + fields[2]);
        }

        String nameOrig = fields[3];
        BigDecimal oldBalanceOrig = new BigDecimal(fields[4]);
        BigDecimal newBalanceOrig = new BigDecimal(fields[5]);

        String nameDest = fields[6];
        BigDecimal oldBalanceDest = new BigDecimal(fields[7]);
        BigDecimal newBalanceDest = new BigDecimal(fields[8]);

        if(fields[9].isEmpty() || fields[9].isBlank() || fields[9].equals("null")){
            throw new IllegalArgumentException("Is fraud must be a boolean value (true or false): " + fields[9]);
        }
        Boolean isFraud = Boolean.parseBoolean(fields[9]);
        if(fields[10].isEmpty() || fields[10].isBlank() || fields[10].equals("null")){
            throw new IllegalArgumentException("isFlaggedFraud must be a boolean value (true or false): "+ fields[10]);
        }
        Boolean isFlaggedFraud = Boolean.parseBoolean(fields[10]);
            var transaction = new Transaction(step, type, amount, new TransactionCustomer(nameOrig, oldBalanceOrig, newBalanceOrig), new TransactionCustomer(nameDest, oldBalanceDest, newBalanceDest), isFraud, isFlaggedFraud);
            transactions.add(transaction);
            return Optional.of(transaction);
       }catch (Exception ex){
            System.err.println("Erro: " + line + " | " + ex.getClass().getName()+": "+ ex.getMessage());
        }
        return Optional.empty();


    }

       @SuppressWarnings( "unused")
       public List<Transaction> getTransactions() {
       return transactions;
       }

}