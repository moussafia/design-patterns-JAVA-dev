package ma.enset.problem;

public class TestWithoutFactory {
    public static void main(String[] args) {
        //Duplication: the same if/else is copied in every class.
        //Tight coupling: OrderService knows EmailNotification and SmsNotification directly.
        OrderService orderService = new OrderService();
        orderService.confirmOrder("sms");
        PaymentService paymentService = new PaymentService();
        paymentService.notifyPayment("sms");
    }
}
