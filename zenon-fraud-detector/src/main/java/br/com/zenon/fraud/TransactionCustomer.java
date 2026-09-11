package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.Objects;

public record TransactionCustomer(String name, BigDecimal oldBalance, BigDecimal newBalance) {

    public TransactionCustomer{
        Objects.requireNonNull(name);
        Objects.requireNonNull(oldBalance);
        Objects.requireNonNull(newBalance);

        if(name.isBlank() || name.equals("null")){
            throw new IllegalArgumentException("Name must be a non-empty string: " + name);
        }

        if(newBalance.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Balance must be a positive number: " + newBalance);
        }

        if (oldBalance.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Balance must be a positive number: " + oldBalance);
        }

    }

    @Override
    public String toString() {
        return "TransactionCustomer{" +
                "name='" + name + '\'' +
                ", oldBalance=" + oldBalance +
                ", newBalance=" + newBalance +
                '}';
    }
}


