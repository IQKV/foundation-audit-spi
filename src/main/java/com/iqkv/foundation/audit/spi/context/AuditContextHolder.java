package com.iqkv.foundation.audit.spi.context;

import com.iqkv.foundation.audit.model.event.AuditActor;

/**
 * Thread-local holder for the audit context.
 * Used to propagate client IP and User-Agent across the service layer.
 */
public final class AuditContextHolder {

  private static final ThreadLocal<AuditActor> CONTEXT = new ThreadLocal<>();

  private AuditContextHolder() {
    // Utility class
  }

  /**
   * Sets the audit actor for the current thread.
   *
   * @param actor the actor to set
   */
  public static void setContext(AuditActor actor) {
    CONTEXT.set(actor);
  }

  /**
   * Returns the audit actor for the current thread.
   *
   * @return the actor, or null if not set
   */
  public static AuditActor getContext() {
    return CONTEXT.get();
  }

  /**
   * Clears the context for the current thread.
   */
  public static void clearContext() {
    CONTEXT.remove();
  }
}
