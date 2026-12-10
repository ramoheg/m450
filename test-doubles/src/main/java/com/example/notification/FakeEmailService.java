package com.example.notification;

import java.util.ArrayList;
import java.util.List;

public class FakeEmailService implements EmailService {
    private final List<String> sentEmails = new ArrayList<>();

    @Override
    public void sendEmail(String to, String message) {
        sentEmails.add(to + ": " + message);
    }

    public List<String> getSentEmails() {
        return sentEmails;
    }
}
