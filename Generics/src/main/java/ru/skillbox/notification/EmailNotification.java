package ru.skillbox.notification;

import java.util.List;

public class EmailNotification implements Notification {
  private String subject;
  private String message;
  private List<String> recipients;

  public EmailNotification(String subject, String message, List<String> recipients) {
    this.subject = subject;
    this.message = message;
    this.recipients = recipients;
  }

  @Override
  public String formattedMessage() {
    return "<p>" + message + "</p>";
  }

  public String getSubject() { return subject; }
  public List<String> getRecipients() { return recipients; }

}
