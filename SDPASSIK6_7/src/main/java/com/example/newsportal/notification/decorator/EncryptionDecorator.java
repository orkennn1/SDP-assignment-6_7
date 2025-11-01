package com.example.newsportal.notification.decorator;

import com.example.newsportal.model.Article;
import com.example.newsportal.model.Subscriber;

/**
 * Простая "символическая" обёртка шифрования:
 * она заменяет тело статьи перед отправкой.
 */
public class EncryptionDecorator extends NotificationDecorator {

    public EncryptionDecorator(com.example.newsportal.notification.NotificationStrategy inner) {
        super(inner);
    }

    @Override
    public void send(Subscriber to, Article article) {
        // Создаём новую Article с "зашифрованным" телом (упрощённо)
        Article encrypted = new Article(article.getTitle(), "[ENCRYPTED]" + article.getBody());
        System.out.printf("[ENCRYPT] Контент зашифрован для %s%n", to.getName());
        inner.send(to, encrypted);
    }
}
