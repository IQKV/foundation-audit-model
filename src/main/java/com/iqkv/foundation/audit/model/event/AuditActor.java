package com.iqkv.foundation.audit.model.event;

import java.io.Serializable;

/**
 * Represents the actor who performed the audited action.
 *
 * @param id             Subject ID (e.g., user id)
 * @param type           Actor type (e.g., USER, SYSTEM, ANONYMOUS)
 * @param email          Email address of the actor
 * @param ipAddress      IP address of the actor
 * @param userAgent      User agent of the actor's client
 * @param impersonatorId If an admin is acting on behalf of a user, this is the admin's ID
 */
public record AuditActor(
    String id,
    String type,
    String email,
    String ipAddress,
    String userAgent,
    String impersonatorId
) implements Serializable {
}
