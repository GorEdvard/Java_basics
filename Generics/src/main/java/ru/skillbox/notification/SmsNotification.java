package ru.skillbox.notification;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

@Getter
@AllArgsConstructor
@ToString
public class SmsNotification implements Notification {
  private String message;
  private List<String> phoneNumbers;

  @Override
  public String formattedMessage() {
    return message;
  }
}

