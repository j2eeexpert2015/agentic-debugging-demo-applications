package org.learningfromexperience.demo.java.imports;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.learningfromexperience.demo.java.imports.TransactionImporter.ImportResult;

public class TransactionImportApp {

    private static final String RESOURCE = "/imports/transactions.csv";

    public static void main(String[] args) {
        List<String> lines = readDataLines(RESOURCE);
        ImportResult result = new TransactionImporter().importLines(lines);

        System.out.println("Import finished.");
        System.out.println("Records read:     " + result.linesRead());
        System.out.println("Records imported: " + result.imported().size());
        System.out.println("Total amount:     " + result.total());
    }

    private static List<String> readDataLines(String resourceName) {
        InputStream input = TransactionImportApp.class.getResourceAsStream(resourceName);
        if (input == null) {
            throw new IllegalArgumentException("Resource not found: " + resourceName);
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
            return reader.lines()
                    .skip(1)
                    .filter(line -> !line.isBlank())
                    .toList();
        } catch (IOException error) {
            throw new UncheckedIOException("Cannot read " + resourceName, error);
        }
    }
}
