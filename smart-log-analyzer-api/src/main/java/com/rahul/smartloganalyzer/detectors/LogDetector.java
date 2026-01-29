package com.rahul.smartloganalyzer.detectors;

public interface LogDetector {
    boolean isError(String line);
    String normalize(String line);
    String source();
}
