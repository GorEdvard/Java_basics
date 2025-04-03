package ru.skillbox;

import ru.skillbox.notification.*;
import java.util.Arrays;


public class Main {
    public static void main(String[] args) {
        EmailNotification email = new EmailNotification("Welcome", "Спасибо за регистрацию на сервисе!", Arrays.asList("user@example.com"));
        SmsNotification sms = new SmsNotification("Спасибо за регистрацию на сервисе!", Arrays.asList("+123456789"));
        PushNotification push = new PushNotification("Notification", "Спасибо за регистрацию на сервисе!", "user123");

        EmailSender emailSender = new EmailSender();
        SmsSender smsSender = new SmsSender();
        PushSender pushSender = new PushSender();

        emailSender.send(email);
        smsSender.send(sms);
        pushSender.send(push);
    }
}
