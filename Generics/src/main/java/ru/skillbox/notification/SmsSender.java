package ru.skillbox.notification;

public class SmsSender implements NotificationSender<SmsNotification> {
  @Override
  public void send(SmsNotification notification) {
    System.out.println("Sending SMS: " + notification.formattedMessage());
  }
}
