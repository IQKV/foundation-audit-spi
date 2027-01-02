/**
 * Service Provider Interface (SPI) for the Audit subsystem.
 *
 * <p>This module defines the contracts and abstractions that allow different
 * audit log implementations to be plugged into the iQ Key Value platform without
 * tight coupling.
 *
 * <h2>Core Philosophy</h2>
 * <p>The iQ Key Value platform follows the principle of flexibility and "no vendor lock-in".
 * This SPI package provides the official contract that any audit provider
 * (default implementation, custom solution, or third-party integration)
 * must follow.
 *
 * <h2>Main Components</h2>
 * <ul>
 *   <li>{@link AuditLogService} — Primary interface for logging activity</li>
 *   <li>{@link AuditEventPublisher} — Interface for publishing events to external brokers</li>
 *   <li>{@link ActivityLogRepository} — Contract for audit log persistence and retrieval</li>
 *   <li>{@link AuditProvider} — Marker interface for Spring Boot auto-configuration</li>
 *   <li>{@code context/} — Technical utilities for cross-service context propagation</li>
 * </ul>
 *
 * <h2>Usage</h2>
 * <p>Services should depend on this SPI module rather than any concrete implementation.
 * The actual provider is selected via configuration:
 * </p>
 * <pre>
 * iqkv:
 *   audit:
 *     provider: default    # or: elasticsearch, custom, none
 * </pre>
 *
 */
package com.iqkv.foundation.audit.spi;
