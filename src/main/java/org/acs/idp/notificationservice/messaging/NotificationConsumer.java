package org.acs.idp.notificationservice.messaging;

import org.acs.idp.notificationservice.model.Notification;
import org.acs.idp.notificationservice.store.NotificationStore;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Component
public class NotificationConsumer {
    private static final Logger log = LoggerFactory.getLogger(NotificationConsumer.class);

    private final NotificationStore store;

    public NotificationConsumer(NotificationStore store) {
        this.store = store;
    }

    @RabbitListener(queues = "${notifications.queue}")
    public void onCommentCreated(Map<String, Object> event) {
        log.info("Received comment.created event: {}", event);

        String recipientEmail = (String) event.get("recipientEmail");
        if (recipientEmail == null) {
            log.warn("Event missing recipientEmail, skipping");
            return;
        }

        UUID questId = UUID.fromString((String) event.get("questId"));
        String authorEmail = (String) event.get("authorEmail");
        String contentPreview = (String) event.get("contentPreview");
        Instant occurredAt = Instant.parse((String) event.get("occurredAt"));

        Notification notification = new Notification(questId, authorEmail, contentPreview, occurredAt);
        store.add(recipientEmail, notification);

        log.info("Stored notification for {}: comment by {} on quest {}",
                recipientEmail, authorEmail, questId);
    }
}
