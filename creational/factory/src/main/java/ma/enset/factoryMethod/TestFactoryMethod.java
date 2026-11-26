package ma.enset.factoryMethod;

public class TestFactoryMethod {

    public static void main(String[] args) {

        OrderService orderService = new SmsOrderService();
        orderService.confirmOrder();

        PaymentService paymentService = new SmsPaymentService();
        paymentService.notifyPayment();

        OrderService pushOrder = new PushOrderService();
        pushOrder.confirmOrder();
    }

}
