package ru.skillbox.notification;

public interface NotificationSender<T extends Notification> {
  void send(T notification);
}