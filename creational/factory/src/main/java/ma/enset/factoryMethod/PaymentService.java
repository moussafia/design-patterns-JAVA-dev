package ma.enset.factoryMethod;

import ma.enset.notification.Notification;

abstract class PaymentService {
    protected abstract Notification createNotification();

    public void notifyPayment() {
        Notification notification = createNotification();
        notification.send("Payment received");
    }
}
