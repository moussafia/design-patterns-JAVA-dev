package ma.enset.simpleFactory;

import ma.enset.notification.Notification;

public class PaymentService {
    public void notifyPayment(String type){
        Notification n = NotificationFactory.createNotification(type);
        n.send("Payment received");
    }
}
