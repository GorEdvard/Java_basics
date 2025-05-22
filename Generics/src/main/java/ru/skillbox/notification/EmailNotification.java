package ru.skillbox.notification;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

@Getter
@AllArgsConstructor
@ToString
public class EmailNotification implements Notification {
  private String subject;
  private String message;
  private List<String> recipients;

  @Override
  public String formattedMessage() {
    return "<p>" + message + "</p>";
  }
}

