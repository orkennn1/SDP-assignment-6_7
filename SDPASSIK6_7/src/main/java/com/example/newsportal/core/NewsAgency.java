package com.example.newsportal.core;

import com.example.newsportal.model.Article;
import com.example.newsportal.model.Subscriber;

import java.util.ArrayList;
import java.util.List;

public class NewsAgency {
    private final List<Subscriber> subscribers = new ArrayList<>();

    public void register(Subscriber s) {
        if (!subscribers.contains(s)) {
            subscribers.add(s);
            System.out.println("Зарегистрирован: " + s.getName());
        }
    }

    public void unregister(Subscriber s) {
        subscribers.remove(s);
        System.out.println("Отписан: " + s.getName());
    }

    public void publish(Article article) {
        System.out.println("\n--- Публикация: " + article.getTitle() + " ---");
        for (Subscriber s : new ArrayList<>(subscribers)) {
            s.receive(article);
        }
    }
}
