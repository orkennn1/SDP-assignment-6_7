package com.example.newsportal.notification.decorator;

import com.example.newsportal.model.Article;
import com.example.newsportal.model.Subscriber;

/**
 * Декоратор логирования перед и после отправки.
 */
public class LoggingDecorator extends NotificationDecorator {

    public LoggingDecorator(com.example.newsportal.notification.NotificationStrategy inner) {
        super(inner);
    }

    @Override
    public void send(Subscriber to, Article article) {
        System.out.printf("[LOG] Начинаем отправку '%s' пользователю %s%n",
                article.getTitle(), to.getName());
        inner.send(to, article);
        System.out.printf("[LOG] Отправка завершена для %s%n", to.getName());
    }
}
