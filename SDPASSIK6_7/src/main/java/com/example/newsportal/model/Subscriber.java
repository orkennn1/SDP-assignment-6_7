package com.example.newsportal.model;

import com.example.newsportal.notification.NotificationStrategy;

public class Subscriber {
    private final String name;
    private final String contact;
    private NotificationStrategy strategy;

    public Subscriber(String name, String contact, NotificationStrategy strategy) {
        this.name = name;
        this.contact = contact;
        this.strategy = strategy;
    }

    public String getName() { return name; }
    public String getContact() { return contact; }

    public void setStrategy(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    public void receive(Article article) {
        if (strategy == null) {
            System.out.println(name + " не получил уведомление — стратегия не задана.");
            return;
        }
        strategy.send(this, article);
    }
}
