package com.rahul.smartloganalyzer.detectors;

import java.util.regex.Pattern;

public class LinuxDetector implements LogDetector {

    private static final Pattern ERROR_PATTERN =
            Pattern.compile(".*(error|failed|panic|segfault|oom|denied).*",
                    Pattern.CASE_INSENSITIVE);

    @Override
    public boolean isError(String line) {
        return ERROR_PATTERN.matcher(line).matches();
    }

    @Override
    public String normalize(String line) {
        String msg = line;

        msg = msg.replaceAll("\\b(pid|PID)\\s*\\d+", "pid <id>");
        msg = msg.replaceAll("\\d+\\.\\d+\\.\\d+\\.\\d+", "<ip>");
        msg = msg.replaceAll("\\d+", "<id>");

        return msg.trim();
    }

    @Override
    public String source() {
        return "Linux/Mac";
    }
}
