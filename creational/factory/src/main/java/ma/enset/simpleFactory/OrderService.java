package ma.enset.simpleFactory;

import ma.enset.notification.Notification;

public class OrderService {
    public void confirmOrder(String type){
        Notification n = NotificationFactory.createNotification(type);
        n.send("your order has been confirmed");
    }
}
