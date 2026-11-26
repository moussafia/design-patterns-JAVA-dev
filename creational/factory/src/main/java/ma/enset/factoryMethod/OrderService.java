package ma.enset.factoryMethod;

import ma.enset.notification.Notification;

abstract class OrderService {
    // 🏭 FACTORY METHOD
    protected abstract Notification createNotification();

    // Workflow written once
    public void confirmOrder() {
        // ... business logic of the order ...
        Notification notification = createNotification();
        notification.send("Your order is confirmed");

    }
}
