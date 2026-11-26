package ma.enset.factoryMethod;

import ma.enset.notification.EmailNotification;
import ma.enset.notification.Notification;

public class EmailPaymentService extends PaymentService {

    @Override
    protected Notification createNotification() {
        return new EmailNotification();
    }
}
