package com.iqkv.foundation.audit.model.event;

/**
 * Interface for events that can be enriched with audit information.
 */
public interface AuditableEvent {

  /**
   * Returns the audit actor associated with this event.
   *
   * @return the audit actor
   */
  AuditActor getActor();

  /**
   * Sets the audit actor for this event.
   *
   * @param actor the audit actor to set
   */
  void setActor(AuditActor actor);
}
