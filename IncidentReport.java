package com.rikkei.express.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IncidentReport {
    private String incidentId;
    private LocalDateTime timestamp;
    private IncidentSeverity severity;
    private int delayedOrdersCount;
    private BigDecimal totalCodAnomalyAmount;
    private List<String> affectedWaybillIds;
    private String rootCauseAnalysis;
    private List<String> recommendedActions;
    private String archivedZipPath;
    private String markdownReportPath;
}
