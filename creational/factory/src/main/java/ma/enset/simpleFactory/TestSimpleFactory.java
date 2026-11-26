package ma.enset.simpleFactory;



public class TestSimpleFactory {
    public static void main(String[] args) {
    //That violates the Open/Closed Principle (open for extension, closed for modification).
        OrderService orderService = new OrderService();
        orderService.confirmOrder("sms");
        PaymentService paymentService = new PaymentService();
        paymentService.notifyPayment("sms");
    }
}
