package ru.skillbox.notification;

import java.util.List;

public class SmsNotification implements Notification {
  private String message;
  private List<String> phoneNumbers;

  public SmsNotification(String message, List<String> phoneNumbers) {
    this.message = message;
    this.phoneNumbers = phoneNumbers;
  }

  @Override
  public String formattedMessage() {
    return message;
  }

  public List<String> getPhoneNumbers() { return phoneNumbers; }

}
