package com.iqkv.foundation.audit.spi;

/**
 * Marker interface for audit providers.
 * Each implementation (PostgreSQL, Elasticsearch, etc.) should implement this.
 */
public interface AuditProvider {
  /**
   * Returns the name of the provider.
   *
   * @return provider name
   */
  String getName();
}
