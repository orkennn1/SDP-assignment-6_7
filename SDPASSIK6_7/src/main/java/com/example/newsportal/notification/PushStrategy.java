package com.example.newsportal.notification;

import com.example.newsportal.model.Article;
import com.example.newsportal.model.Subscriber;

public class PushStrategy implements NotificationStrategy {
    @Override
    public void send(Subscriber to, Article article) {
        System.out.printf("[PUSH] %s — \"%s\" (push delivered)%n",
                to.getName(), article.getTitle());
    }
}
