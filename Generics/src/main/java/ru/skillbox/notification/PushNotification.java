package ru.skillbox.notification;

public class PushNotification implements Notification {
  private String title;
  private String message;
  private String account;

  public PushNotification(String title, String message, String account) {
    this.title = title;
    this.message = message;
    this.account = account;
  }

  @Override
  public String formattedMessage() {
    return "\uD83D\uDC4B " + message;
  }
  public String getTitle() { return title; }
  public String getAccount() { return account; }

}