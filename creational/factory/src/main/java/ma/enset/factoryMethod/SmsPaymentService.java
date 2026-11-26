package ma.enset.factoryMethod;

import ma.enset.notification.Notification;
import ma.enset.notification.SmsNotification;

public class SmsPaymentService extends PaymentService {

    @Override
    protected Notification createNotification() {
        return new SmsNotification();
    }
}
