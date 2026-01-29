package com.rahul.smartloganalyzer.detectors;

import java.util.regex.Pattern;

public class HadoopDetector implements LogDetector {

    private static final Pattern ERROR_PATTERN =
            Pattern.compile(".*(ERROR|FATAL|Exception|Caused by).*");

    @Override
    public boolean isError(String line) {
        return ERROR_PATTERN.matcher(line).matches();
    }

    @Override
    public String normalize(String line) {
        String msg = line;

        msg = msg.replaceAll("application_\\d+_\\d+", "application_<id>");
        msg = msg.replaceAll("container_\\d+_\\d+_\\d+_\\d+", "container_<id>");
        msg = msg.replaceAll("\\d+", "<id>");

        return msg.trim();
    }

    @Override
    public String source() {
        return "Hadoop/Spark";
    }
}

