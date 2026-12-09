package com.hexaware.payment;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class PaymentIngestionApp {
    public record PaymentRecord(String txnId, String mode, double amount) {}

    public static void main(String[] args) {
        String inputCsv = "Day-16/Set1_PaymentFileIngestion/payments_200.csv";
        String errorLog = "Day-16/Set1_PaymentFileIngestion/error_summary.txt";

        List<PaymentRecord> validRecords = new ArrayList<>();
        List<String> errorTypes = new ArrayList<>();

        // try-with-resources: AuditWriter closes after BufferedReader (reverse declaration order)
        try (
            BufferedReader reader = new BufferedReader(new FileReader(inputCsv)) {
                @Override public void close() throws IOException {
                    System.out.println("[BufferedReader] Closing CSV reader...");
                    super.close();
                }
            };
            AuditWriter audit = new AuditWriter(errorLog)
        ) {
            String line;
            int rowNum = 0;
            while ((line = reader.readLine()) != null) {
                rowNum++;
                if (rowNum == 1 && line.startsWith("txn_id")) continue;
                try {
                    validRecords.add(parseRow(line));
                } catch (InvalidAmountException e) {
                    errorTypes.add("InvalidAmountException");
                    audit.writeError("Row " + rowNum + " [InvalidAmount]: " + e.getMessage());
                } catch (ValidationException e) {
                    errorTypes.add("ValidationException");
                    audit.writeError("Row " + rowNum + " [Validation]: " + e.getMessage());
                } catch (PaymentException e) {
                    errorTypes.add("PaymentException");
                    audit.writeError("Row " + rowNum + " [Payment]: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("I/O failure during payment ingestion: " + e.getMessage());
        }

        // Stream analytics: failure counts per error type & total amount per payment mode
        Map<String, Long> errorCounts = errorTypes.stream()
            .collect(Collectors.groupingBy(e -> e, Collectors.counting()));
        Map<String, Double> totalsByMode = validRecords.stream()
            .collect(Collectors.groupingBy(PaymentRecord::mode, Collectors.summingDouble(PaymentRecord::amount)));

        System.out.println("Valid Records: " + validRecords.size());
        System.out.println("Error Counts: " + errorCounts);
        System.out.println("Totals by Payment Mode: " + totalsByMode);
    }

    private static PaymentRecord parseRow(String line) throws PaymentException {
        String[] parts = line.split(",");
        if (parts.length != 3) {
            throw new ValidationException("Malformed CSV row: " + line);
        }
        try {
            double amt = Double.parseDouble(parts[2].trim());
            if (amt <= 0) {
                throw new InvalidAmountException("Amount must be positive: " + amt);
            }
            return new PaymentRecord(parts[0].trim(), parts[1].trim(), amt);
        } catch (NumberFormatException nfe) {
            throw new InvalidAmountException("Non-numeric amount: " + parts[2], nfe);
        }
    }
}
