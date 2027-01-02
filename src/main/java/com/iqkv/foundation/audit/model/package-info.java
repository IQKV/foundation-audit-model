/**
 * Shared domain model for audit logging across the iQ Key Value platform.
 *
 * <p>This module contains neutral, implementation-independent data structures,
 * events, records, and enums used for consistent activity tracking.
 *
 * <p>It is designed to be used by:
 * <ul>
 *   <li>Service implementations (IAM, Billing, future domain services)</li>
 *   <li>Audit providers (default or custom)</li>
 *   <li>Client applications (Platform Admin UI)</li>
 * </ul>
 *
 * <h2>Package Structure</h2>
 * <ul>
 *   <li>{@code event/} — Normalized audit events and actor records</li>
 *   <li>{@code enums/} — Controlled vocabulary (ActivitySeverity, ActivityAction, EntityType)</li>
 * </ul>
 *
 * <p>All classes in this module are intentionally lightweight and serializable
 * to support efficient event publishing and storage across different backends.
 *
 * @since 0.3.0
 * @see com.iqkv.foundation.audit.spi
 */
package com.iqkv.foundation.audit.model;
