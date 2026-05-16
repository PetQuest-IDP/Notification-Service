package org.acs.idp.notificationservice.store;

import org.acs.idp.notificationservice.model.Notification;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class NotificationStore {
    private final Map<String, List<Notification>> notifications = new ConcurrentHashMap<>();

    public void add(String recipientEmail, Notification notification) {
        notifications.computeIfAbsent(recipientEmail, k -> Collections.synchronizedList(new ArrayList<>()))
                .add(notification);
    }

    public List<Notification> drain(String email) {
        List<Notification> list = notifications.remove(email);
        return list == null ? List.of() : new ArrayList<>(list);
    }
}
