package ru.skillbox.notification;


public class PushSender implements NotificationSender<PushNotification> {
  @Override
  public void send(PushNotification notification) {
    System.out.println("Sending Push: " + notification.formattedMessage());
  }
}