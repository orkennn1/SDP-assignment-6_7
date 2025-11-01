package com.example.newsportal;

import com.example.newsportal.core.NewsAgency;
import com.example.newsportal.factory.NotificationFactory;
import com.example.newsportal.model.Article;
import com.example.newsportal.model.Subscriber;
import com.example.newsportal.notification.decorator.EncryptionDecorator;
import com.example.newsportal.notification.decorator.LoggingDecorator;

public class Main {
    public static void main(String[] args) {
        NewsAgency agency = new NewsAgency();


        Subscriber alice = NotificationFactory.createSubscriber("Alan", "Alan@mail.com", "email");
        Subscriber bob   = NotificationFactory.createSubscriber("Bibarys", "+7701...", "sms");
        Subscriber kate  = NotificationFactory.createSubscriber("Kausar", "device-123", "push");


        alice.setStrategy(new LoggingDecorator(NotificationFactory.createStrategy("email")));
        bob.setStrategy(new EncryptionDecorator(NotificationFactory.createStrategy("sms")));



        agency.register(alice);
        agency.register(bob);
        agency.register(kate);


        agency.publish(new Article("AI в образовании", "Короткий текст статьи..."));

        kate.setStrategy(new LoggingDecorator(NotificationFactory.createStrategy("email")));
        agency.publish(new Article("Обновление системы", "Информация об обновлении..."));

        
        agency.unregister(bob);
        agency.publish(new Article("Ещё новость", "Ещё текст..."));
    }
}
