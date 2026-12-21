package com.iqkv.foundation.audit.spi;

import com.iqkv.foundation.audit.model.event.AuditEvent;

/**
 * Main interface for logging audit events.
 */
public interface AuditLogService {

  /**
   * Logs an audit event.
   *
   * @param event the audit event to log
   */
  void log(AuditEvent event);
}
