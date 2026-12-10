package com.example.notification;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NotificationServiceTest {
    @Test
    public void shouldSendNotification() {
        FakeEmailService fakeEmailService = new FakeEmailService();
        NotificationService notificationService = new NotificationService(fakeEmailService);

        notificationService.notifyUser("max@example.com", "Hello World!");

        assertEquals(1, fakeEmailService.getSentEmails().size());
        assertEquals("max@example.com: Hello World!", fakeEmailService.getSentEmails().get(0));
    }
}
