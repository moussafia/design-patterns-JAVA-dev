package ma.enset.problem;

import ma.enset.notification.EmailNotification;
import ma.enset.notification.Notification;
import ma.enset.notification.SmsNotification;

public class PaymentService {

    public void notifyPayment(String type) {
        Notification n;
        if (type.equals("email")) {
            n = new EmailNotification();
        }else if(type.equals("sms")) {
            n = new SmsNotification();
        }else {
            throw new IllegalArgumentException("Unknown type");
        }
        n.send("Payment received");
    }

}
