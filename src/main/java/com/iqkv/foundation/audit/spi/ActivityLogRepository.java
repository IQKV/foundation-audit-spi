package com.iqkv.foundation.audit.spi;

import java.util.Optional;
import java.util.UUID;

import com.iqkv.foundation.audit.model.event.AuditEvent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Interface for audit log persistence.
 */
public interface ActivityLogRepository {

  /**
   * Persists an audit event.
   *
   * @param event the event to persist
   */
  void save(AuditEvent event);

  /**
   * Finds an audit event by its ID.
   *
   * @param id event identifier
   * @return the event if found
   */
  Optional<AuditEvent> findById(UUID id);

  /**
   * Finds audit events with pagination and basic filtering.
   *
   * @param tenantKey optional tenant filter
   * @param pageable  pagination information
   * @return page of audit events
   */
  Page<AuditEvent> findAllByTenantKey(String tenantKey, Pageable pageable);
}
