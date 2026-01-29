package com.rahul.smartloganalyzer.analyzer;

import com.rahul.smartloganalyzer.detectors.LogDetector;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LogAnalyzerEngine {

    private final List<LogDetector> detectors;

    public LogAnalyzerEngine(List<LogDetector> detectors) {
        this.detectors = detectors;
    }

    public Map<String, Integer> analyze(String filePath) {
        Map<String, Integer> result = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                for (LogDetector detector : detectors) {
                    if (detector.isError(line)) {
                        String key =
                                "[" + detector.source() + "] " +
                                        detector.normalize(line);

                        result.put(key, result.getOrDefault(key, 0) + 1);
                        break; // IMPORTANT
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("File read error: " + e.getMessage());
        }

        return result;
    }
}
