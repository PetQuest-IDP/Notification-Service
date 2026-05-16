package org.acs.idp.notificationservice.controller;

import org.acs.idp.notificationservice.model.Notification;
import org.acs.idp.notificationservice.security.CurrentUser;
import org.acs.idp.notificationservice.store.NotificationStore;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
    private final NotificationStore store;

    public NotificationController(NotificationStore store) {
        this.store = store;
    }

    @GetMapping
    public ResponseEntity<List<Notification>> getMyNotifications() {
        String email = CurrentUser.getEmail();
        List<Notification> notifications = store.drain(email);
        return ResponseEntity.ok(notifications);
    }
}
