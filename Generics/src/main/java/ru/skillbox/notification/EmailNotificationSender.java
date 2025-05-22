package ru.skillbox.notification;

import java.util.List;


public class EmailNotificationSender implements NotificationSender<EmailNotification> {
  @Override
  public void send(EmailNotification notification) {
    System.out.println("EMAIL");
    System.out.println("subject: " + notification.getSubject());
    System.out.println("receivers: " + String.join(", ", notification.getRecipients()));
    System.out.println("message: " + notification.formattedMessage());
    System.out.println();
  }

  @Override
  public void send(List<EmailNotification> notifications) {
    for (EmailNotification notification : notifications) {
      send(notification);
    }
  }

}

