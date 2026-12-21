package com.iqkv.foundation.audit.spi.context;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.iqkv.foundation.audit.model.event.AuditActor;
import org.springframework.lang.NonNull;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Spring Web interceptor that populates the {@link AuditContextHolder} from
 * incoming X-Audit headers.
 */
public class AuditContextInterceptor implements HandlerInterceptor {

  @Override
  public boolean preHandle(@NonNull HttpServletRequest request,
                           @NonNull HttpServletResponse response,
                           @NonNull Object handler) {
    final String ipAddress = request.getHeader("X-Audit-IP");
    final String userAgent = request.getHeader("X-Audit-UA");

    if (ipAddress != null || userAgent != null) {
      final AuditActor actor = new AuditActor(
          null, // id will be populated from security context if needed
          null, // type
          null, // email
          ipAddress,
          userAgent,
          null  // impersonatorId
      );
      AuditContextHolder.setContext(actor);
    }

    return true;
  }

  @Override
  public void afterCompletion(@NonNull HttpServletRequest request,
                              @NonNull HttpServletResponse response,
                              @NonNull Object handler,
                              Exception ex) {
    AuditContextHolder.clearContext();
  }
}
