package com.rahul.smartloganalyzer.detectors;

public class AndroidDetector implements LogDetector {

    @Override
    public boolean isError(String line) {
        return line.contains(" E ") || line.contains("FATAL EXCEPTION");
    }

    @Override
    public String normalize(String line) {
        String msg = line;

        // Remove leading timestamp + pid/tid block if present
        // Example: 01-29 12:34:56.789  1234  5678 E Tag:
        msg = msg.replaceFirst(
                "^\\d{2}-\\d{2}\\s+\\d{2}:\\d{2}:\\d{2}\\.\\d+\\s+\\d+\\s+\\d+\\s+[A-Z]\\s+[^:]+:",
                ""
        );

        // Normalize package/class names line numbers
        msg = msg.replaceAll("\\(.*?\\.java:\\d+\\)", "(<file>:<line>)");

        // Normalize memory addresses / hex
        msg = msg.replaceAll("0x[0-9a-fA-F]+", "<hex>");

        // Normalize standalone numbers (but keep words intact)
        msg = msg.replaceAll("\\b\\d+\\b", "<id>");

        return msg.trim();
    }

    @Override
    public String source() {
        return "Android";
    }
}
