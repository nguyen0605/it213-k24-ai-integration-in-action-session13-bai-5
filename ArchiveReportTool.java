package com.rikkei.express.tool;

import com.rikkei.express.model.IncidentReport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@Component
public class ArchiveReportTool {
    private static final Logger log = LoggerFactory.getLogger(ArchiveReportTool.class);

    public String writeMarkdownReport(IncidentReport report, String markdownContent) throws IOException {
        String filename = report.getSeverity() + "_incident_audit.md";
        log.info("[FileSystem MCP Server] Writing incident markdown report to {}", filename);
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(markdownContent);
        }
        return filename;
    }

    public String archiveLogsAndReport(String logContent, String markdownFilename) throws IOException {
        String zipFilename = "incident_archive_" + System.currentTimeMillis() + ".zip";
        log.info("[Custom Archive Tool] Creating compressed zip package: {}", zipFilename);
        
        try (ZipOutputStream zos = new ZipOutputStream(Files.newOutputStream(Paths.get(zipFilename)))) {
            ZipEntry logEntry = new ZipEntry("sanitized_incident.log");
            zos.putNextEntry(logEntry);
            zos.write(logContent.getBytes());
            zos.closeEntry();

            if (new File(markdownFilename).exists()) {
                ZipEntry reportEntry = new ZipEntry(markdownFilename);
                zos.putNextEntry(reportEntry);
                zos.write(Files.readAllBytes(Paths.get(markdownFilename)));
                zos.closeEntry();
            }
        }
        log.info("[Custom Archive Tool] Archive created successfully.");
        return zipFilename;
    }
}
