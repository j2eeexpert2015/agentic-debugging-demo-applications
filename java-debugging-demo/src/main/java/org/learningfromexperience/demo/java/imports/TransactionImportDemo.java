package org.learningfromexperience.demo.java.imports;

import java.util.List;

public final class TransactionImportDemo {
    public static void main(String[] args) {
        List<String> records = List.of(
                "TX-001,2026-01-01,120.50", "TX-002,2026-01-01,15.00", "TX-003,2026-01-01,25.00", "TX-004,2026-01-01,9.25",
                "TX-005,2026-01-01,100.00", "TX-006,2026-01-01,12.00", "TX-007,2026-01-01,38.40", "TX-008,2026-01-01,21.00",
                "TX-009,2026-01-01,18.70", "TX-010,2026-01-01,N/A", "TX-011,2026-01-01,32.00", "TX-012,2026-01-01,10.00");
        TransactionImporter.ImportResult result = new TransactionImporter().importLines(records);
        System.out.printf("Input records: %d%nImported records: %d%nTotal: %s%n",
                records.size(), result.imported().size(), result.total());
    }
}
