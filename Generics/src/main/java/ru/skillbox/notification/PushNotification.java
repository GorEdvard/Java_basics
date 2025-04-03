package ru.skillbox.notification;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class PushNotification implements Notification {
  private String title;
  private String message;
  private String account;

  @Override
  public String formattedMessage() {
    return "\uD83D\uDC4B " + message;
  }
}
