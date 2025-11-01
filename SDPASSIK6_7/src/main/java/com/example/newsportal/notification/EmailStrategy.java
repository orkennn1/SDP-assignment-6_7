package com.example.newsportal.notification;

import com.example.newsportal.model.Article;
import com.example.newsportal.model.Subscriber;

public class EmailStrategy implements NotificationStrategy {
    @Override
    public void send(Subscriber to, Article article) {
        System.out.printf("[EMAIL] %s <%s> — Новая статья: %s%n",
                to.getName(), to.getContact(), article.getTitle());
    }
}
