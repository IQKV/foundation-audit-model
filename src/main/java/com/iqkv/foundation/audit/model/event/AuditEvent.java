package com.iqkv.foundation.audit.model.event;

import java.io.Serializable;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;

import com.iqkv.foundation.audit.model.enums.ActivitySeverity;

/**
 * Represents a normalized audit event in the platform.
 *
 * @param id           Unique identifier for this event
 * @param action       The action performed (e.g., USER_LOGIN, INVOICE_PAID)
 * @param entityType   The type of entity affected (e.g., USER, TENANT, INVOICE)
 * @param entityId     The ID of the entity affected
 * @param actor        Information about who performed the action
 * @param tenantKey    The tenant context for the action
 * @param severity     The severity level of the action
 * @param details      Dynamic metadata associated with the event
 * @param occurredAt   When the event occurred
 * @param correlationId Trace ID for correlating logs across services
 */
public record AuditEvent(
    UUID id,
    String action,
    String entityType,
    String entityId,
    AuditActor actor,
    String tenantKey,
    ActivitySeverity severity,
    Map<String, Object> details,
    Instant occurredAt,
    String correlationId
) implements Serializable {

  /**
   * Compact constructor to ensure occurredAt and id are never null.
   */
  public AuditEvent {
    if (id == null) {
      id = UUID.randomUUID();
    }
    if (occurredAt == null) {
      occurredAt = Instant.now();
    }
    if (details == null) {
      details = Map.of();
    }
  }
}
