package com.example.newsportal.notification;

import com.example.newsportal.model.Article;
import com.example.newsportal.model.Subscriber;

public interface NotificationStrategy {
    void send(Subscriber to, Article article);
}
