package ru.skillbox.notification;

public class EmailSender implements NotificationSender<EmailNotification> {
  @Override
  public void send(EmailNotification notification) {
    System.out.println("Sending Email: " + notification.formattedMessage());
  }
}