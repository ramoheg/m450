package com.example.notification;

public class NotificationService {
    private final EmailService emailService;

    public NotificationService(EmailService emailService) {
        this.emailService = emailService;
    }

    public void notifyUser(String to, String message) {
        emailService.sendEmail(to, message);
    }
}
