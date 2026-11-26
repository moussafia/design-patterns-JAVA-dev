package ma.enset.factoryMethod;

import ma.enset.notification.Notification;
import ma.enset.notification.SmsNotification;

public class SmsOrderService  extends OrderService {
    @Override
    protected Notification createNotification() {
        return new SmsNotification();
    }
}
