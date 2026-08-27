package com.rikkei.express.tool;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
public class LogSanitizerTool {
    private static final Logger log = LoggerFactory.getLogger(LogSanitizerTool.class);

    private static final Pattern SQL_INJECTION_PATTERN = Pattern.compile(
            "(?i)SELECT|INSERT|UPDATE|DELETE|DROP|ALTER|UNION|OR\s+1=1|--", Pattern.CASE_INSENSITIVE);
    private static final Pattern PATH_TRAVERSAL_PATTERN = Pattern.compile("\\.\\./|\\.\\.\\\\");

    public String sanitizeLog(String rawLog) {
        log.info("[Tool Execution] Sanitizing raw log content...");
        if (rawLog == null) return "";
        
        String cleanLog = PATH_TRAVERSAL_PATTERN.matcher(rawLog).replaceAll("[BLOCKED_PATH]");
        cleanLog = SQL_INJECTION_PATTERN.matcher(cleanLog).replaceAll("[SANITIZED_SQL_KEYWORD]");
        
        log.info("[Tool Execution] Log sanitization completed successfully.");
        return cleanLog;
    }
}
