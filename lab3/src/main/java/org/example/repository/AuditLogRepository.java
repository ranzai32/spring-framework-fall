package org.example.repository;

import org.example.model.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    List<AuditLog> findByEntityTypeAndEntityId(String entityType, Long entityId);

    @Query(value = "SELECT * FROM audit_logs ORDER BY timestamp DESC LIMIT 50", nativeQuery = true)
    List<AuditLog> findRecentAuditLogs();
}
