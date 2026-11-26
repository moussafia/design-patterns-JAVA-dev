package ma.enset.factoryMethod;

import ma.enset.notification.Notification;
import ma.enset.notification.PushNotification;

public class PushOrderService extends OrderService {
    @Override
    protected Notification createNotification() {
        return new PushNotification();
    }
}
