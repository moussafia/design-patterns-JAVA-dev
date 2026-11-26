package ma.enset.factoryMethod;

import ma.enset.notification.EmailNotification;
import ma.enset.notification.Notification;

public class EmailOrderService extends OrderService {

    @Override
    protected Notification createNotification() {
        return new EmailNotification();
    }
}
