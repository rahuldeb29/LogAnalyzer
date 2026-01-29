package com.rahul.smartloganalyzer.report;

import java.util.Map;

public class ReportGenerator {

    public static void print(Map<String, Integer> errors) {
        System.out.println("===== LOG ANALYSIS REPORT =====");

        if (errors.isEmpty()) {
            System.out.println("No errors detected.");
            return;
        }

        errors.entrySet().stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .forEach(e -> {
                    System.out.println("Error:");
                    System.out.println(e.getKey());
                    System.out.println("Occurrences: " + e.getValue());
                    System.out.println("--------------------------------");
                });
    }
}
