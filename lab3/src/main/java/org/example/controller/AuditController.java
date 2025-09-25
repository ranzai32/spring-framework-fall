package org.example.controller;

import org.example.model.AuditLog;
import org.example.service.AuditService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit")
public class AuditController {

    private final AuditService auditService;

    public AuditController(AuditService auditService) {
        this.auditService = auditService;
    }

    @GetMapping("/recent")
    public List<AuditLog> getRecentAuditLogs() {
        return auditService.getRecentAuditLogs();
    }

    @GetMapping("/{entityType}/{entityId}")
    public List<AuditLog> getAuditLogs(@PathVariable String entityType, @PathVariable Long entityId) {
        return auditService.getAuditLogs(entityType, entityId);
    }
}
