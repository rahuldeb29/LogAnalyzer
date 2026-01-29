package com.rahul.smartloganalyzer.detectors;

import java.util.regex.*;

public class ApacheDetector implements LogDetector {

    private static final Pattern ERROR_PATTERN =
            Pattern.compile("\\[(error|crit|alert|emerg)\\]", Pattern.CASE_INSENSITIVE);

    @Override
    public boolean isError(String line) {
        return ERROR_PATTERN.matcher(line).find();
    }

    @Override
    public String normalize(String line) {
        String msg = line.replaceAll("\\[.*?\\]", "").trim();
        msg = msg.replaceAll("\\d+\\.\\d+\\.\\d+\\.\\d+", "<ip>");
        msg = msg.replaceAll("\\d+", "<id>");
        return msg;
    }

    @Override
    public String source() {
        return "Apache";
    }
}
