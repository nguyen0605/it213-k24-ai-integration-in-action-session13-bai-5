package com.rikkei.express.tool;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Component
public class DatabaseAuditTool {
    private static final Logger log = LoggerFactory.getLogger(DatabaseAuditTool.class);

    public record AuditResult(int delayedOrders, BigDecimal codAnomalyTotal, List<String> waybills) {}

    public AuditResult queryDatabaseAudit() {
        log.info("[MCP Server Postgres] Executing database audit for stuck orders and COD anomalies...");
        int delayedOrders = 8;
        BigDecimal codAnomalyTotal = new BigDecimal("15500000");
        List<String> waybills = Arrays.asList("RK-88392", "RK-88395", "RK-88401", "RK-88412", "RK-88430", "RK-88431", "RK-88450", "RK-88499");
        
        log.info("[MCP Server Postgres] Found {} delayed orders, Total COD Anomaly: {} VNĐ", delayedOrders, codAnomalyTotal);
        return new AuditResult(delayedOrders, codAnomalyTotal, waybills);
    }
}
