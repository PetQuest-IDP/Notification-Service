package org.acs.idp.notificationservice.model;

import java.time.Instant;
import java.util.UUID;

public record Notification (UUID questId,
                            String authorEmail,
                            String contentPreview,
                            Instant occurredAt) {}
