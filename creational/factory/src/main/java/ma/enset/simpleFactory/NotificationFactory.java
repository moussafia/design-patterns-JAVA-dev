package ma.enset.simpleFactory;

import ma.enset.notification.EmailNotification;
import ma.enset.notification.Notification;
import ma.enset.notification.SmsNotification;

public class NotificationFactory {
    public static Notification createNotification(String type) {
        return switch (type) {
            case "email" -> new EmailNotification();
            case "sms" -> new SmsNotification();
            default -> throw new IllegalArgumentException("Invalid notification type");
        };
    }
}
