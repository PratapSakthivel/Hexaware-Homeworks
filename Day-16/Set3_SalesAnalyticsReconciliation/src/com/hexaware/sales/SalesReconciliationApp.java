package com.hexaware.sales;

import java.util.*;
import java.util.stream.Collectors;

public class SalesReconciliationApp {
    public record SaleOrder(String orderId, String customerId, String region, String city, String category, String month, Double price, int qty) {}

    public static void main(String[] args) {
        List<SaleOrder> raw = List.of(
            new SaleOrder("O1", "C1", "South", "Chennai", "Electronics", "2026-10", 12000.0, 1),
            new SaleOrder("O2", "C1", "South", "Chennai", "Apparel", "2026-10", 2500.0, 2),
            new SaleOrder("O3", "C2", "North", "Delhi", "Electronics", "2026-11", null, 1), // Missing price
            new SaleOrder("O4", "C3", "West", "Mumbai", "Home", "2026-11", 8000.0, 1)
        );

        List<SaleOrder> valid = new ArrayList<>();
        for (SaleOrder o : raw) {
            try {
                if (o.price() == null) throw new DataQualityException("Missing price for " + o.orderId());
                valid.add(o);
            } catch (DataQualityException ex) {
                System.err.println("[DATA QUALITY] " + ex.getMessage());
            }
        }

        Map<String, Double> revenueByCategory = valid.stream()
            .collect(Collectors.groupingBy(SaleOrder::category, Collectors.summingDouble(o -> o.price() * o.qty())));
        Map<Boolean, List<SaleOrder>> highLowPartition = valid.stream()
            .collect(Collectors.partitioningBy(o -> o.price() * o.qty() >= 5000.0));
        Map<String, Map<String, Long>> regionCityCount = valid.stream()
            .collect(Collectors.groupingBy(SaleOrder::region, Collectors.groupingBy(SaleOrder::city, Collectors.counting())));

        System.out.println("Revenue by Category: " + revenueByCategory);
        System.out.println("High-Value Orders (>=5000): " + highLowPartition.get(true).size());
        System.out.println("Region -> City -> Count: " + regionCityCount);
    }
}
