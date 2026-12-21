package com.iqkv.foundation.audit.spi;

import com.iqkv.foundation.audit.model.event.AuditEvent;

/**
 * Interface for publishing audit events to external systems (e.g., RabbitMQ).
 */
public interface AuditEventPublisher {

  /**
   * Publishes an audit event.
   *
   * @param event the event to publish
   */
  void publish(AuditEvent event);
}
