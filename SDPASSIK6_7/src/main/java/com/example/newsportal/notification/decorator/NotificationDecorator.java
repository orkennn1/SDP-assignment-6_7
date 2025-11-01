package com.example.newsportal.notification.decorator;

import com.example.newsportal.model.Article;
import com.example.newsportal.model.Subscriber;
import com.example.newsportal.notification.NotificationStrategy;

/**
 * Базовый декоратор — просто передаёт вызов внутренней стратегии.
 */
public abstract class NotificationDecorator implements NotificationStrategy {
    protected final NotificationStrategy inner;

    protected NotificationDecorator(NotificationStrategy inner) {
        this.inner = inner;
    }
}
