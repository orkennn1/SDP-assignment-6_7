package com.example.newsportal.factory;

import com.example.newsportal.model.Subscriber;
import com.example.newsportal.notification.NotificationStrategy;
import com.example.newsportal.notification.EmailStrategy;
import com.example.newsportal.notification.SMSStrategy;
import com.example.newsportal.notification.PushStrategy;

public class NotificationFactory {

    public static NotificationStrategy createStrategy(String type) {
        if (type == null) return null;
        switch (type.toLowerCase()) {
            case "email": return new EmailStrategy();
            case "sms":   return new SMSStrategy();
            case "push":  return new PushStrategy();
            default: throw new IllegalArgumentException("Неизвестный тип: " + type);
        }
    }

    public static Subscriber createSubscriber(String name, String contact, String strategyType) {
        NotificationStrategy strat = createStrategy(strategyType);
        return new Subscriber(name, contact, strat);
    }
}
