package org.learningfromexperience.demo.java.imports;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class TransactionImporter {

    private final TransactionParser parser = new TransactionParser();

    public ImportResult importLines(List<String> lines) {
        List<Transaction> imported = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;
        for (String line : lines) {
            try {
                Transaction transaction = parser.parse(line);
                imported.add(transaction);
                total = total.add(transaction.amount());
            } catch (InvalidTransactionException error) {
                continue;
            }
        }
        return new ImportResult(lines.size(), imported, total);
    }

    public record ImportResult(int linesRead, List<Transaction> imported, BigDecimal total) {
    }
}
