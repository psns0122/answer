package com.todolist.global.util.mail;

public interface MailService {
  void sendHtmlWithLogo(String to, String subject, String html, String plainTextFallback);
}