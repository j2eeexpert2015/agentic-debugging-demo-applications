package org.learningfromexperience.demo.java.imports;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class TransactionParser {

    private static final int FIELD_COUNT = 3;

    public Transaction parse(String line) {
        String[] fields = line.split(",");
        if (fields.length != FIELD_COUNT) {
            throw new InvalidTransactionException("Expected " + FIELD_COUNT + " fields but found " + fields.length);
        }
        try {
            String transactionId = fields[0];
            LocalDate bookingDate = LocalDate.parse(fields[1]);
            BigDecimal amount = new BigDecimal(fields[2]);
            return new Transaction(transactionId, bookingDate, amount);
        } catch (NumberFormatException | DateTimeParseException error) {
            throw new InvalidTransactionException("Invalid value in transaction " + fields[0], error);
        }
    }
}
