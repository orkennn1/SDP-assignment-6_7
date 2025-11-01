package com.example.newsportal.notification;

import com.example.newsportal.model.Article;
import com.example.newsportal.model.Subscriber;

public class SMSStrategy implements NotificationStrategy {
    @Override
    public void send(Subscriber to, Article article) {
        System.out.printf("[SMS] %s (%s) — Новая статья: %s%n",
                to.getName(), to.getContact(), article.getTitle());
    }
}
