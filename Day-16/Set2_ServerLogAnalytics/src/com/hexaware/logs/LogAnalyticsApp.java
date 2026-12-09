package com.hexaware.logs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LogAnalyticsApp {
    public record LogEntry(String hour, String service, String level, String message, double responseTimeMs) {}

    public static void main(String[] args) throws IOException {
        Path logPath = Path.of("Day-16/Set2_ServerLogAnalytics/sample_server.log");
        List<LogEntry> entries;
        try (Stream<String> lines = Files.lines(logPath)) {
            entries = lines.map(LogAnalyticsApp::parseSafe)
                .flatMap(Optional::stream)
                .toList();
        }

        // First 10 distinct error messages
        List<String> top10Errors = entries.stream()
            .filter(e -> "ERROR".equalsIgnoreCase(e.level()))
            .map(LogEntry::message)
            .sorted()
            .distinct()
            .limit(10)
            .toList();

        // Errors per hour
        Map<String, Long> errorsPerHour = entries.stream()
            .filter(e -> "ERROR".equalsIgnoreCase(e.level()))
            .collect(Collectors.groupingBy(LogEntry::hour, Collectors.counting()));

        // Average response time per service
        Map<String, Double> avgResponsePerService = entries.stream()
            .collect(Collectors.groupingBy(LogEntry::service, Collectors.averagingDouble(LogEntry::responseTimeMs)));

        // Max response time via reduce vs max()
        double maxReduce = entries.stream().map(LogEntry::responseTimeMs).reduce(0.0, Double::max);
        double maxStream = entries.stream().mapToDouble(LogEntry::responseTimeMs).max().orElse(0.0);
        String servicesList = entries.stream().map(LogEntry::service).distinct().collect(Collectors.joining(", "));

        System.out.println("Top 10 Distinct Errors: " + top10Errors);
        System.out.println("Errors/Hour: " + errorsPerHour);
        System.out.println("Avg Response/Service: " + avgResponsePerService);
        System.out.println("Max Response (reduce vs max): " + maxReduce + " / " + maxStream);
        System.out.println("Services: " + servicesList);
    }

    private static Optional<LogEntry> parseSafe(String line) {
        try {
            String[] p = line.split("\\|");
            if (p.length != 5) return Optional.empty();
            return Optional.of(new LogEntry(p[0].trim(), p[1].trim(), p[2].trim(), p[3].trim(), Double.parseDouble(p[4].trim())));
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
