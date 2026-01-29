package com.rahul.smartloganalyzer.controller;

import com.rahul.smartloganalyzer.analyzer.LogAnalyzerEngine;
import com.rahul.smartloganalyzer.detectors.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class LogAnalyzerController {

    @PostMapping(value = "/analyze", consumes = "multipart/form-data")
    public Map<String, Object> analyzeLog(@RequestParam("file") MultipartFile file) {

        Map<String, Object> response = new HashMap<>();

        if (file == null || file.isEmpty()) {
            response.put("error", "No file uploaded");
            return response;
        }

        try {
            File temp = File.createTempFile("upload-", ".log");
            file.transferTo(temp);

            List<LogDetector> detectors = List.of(
                    new ApacheDetector(),
                    new AndroidDetector(),
                    new LinuxDetector(),
                    new HadoopDetector(),
                    new GenericDetector()
            );

            LogAnalyzerEngine engine = new LogAnalyzerEngine(detectors);
            Map<String, Integer> report = engine.analyze(temp.getAbsolutePath());

            temp.delete();

            response.put("fileName", file.getOriginalFilename());
            response.put("totalErrors", report.values().stream().mapToInt(i -> i).sum());
            response.put("errors", report);

        } catch (Exception e) {
            response.put("error", "Analysis failed");
            response.put("details", e.getMessage());
        }

        return response;
    }
}
