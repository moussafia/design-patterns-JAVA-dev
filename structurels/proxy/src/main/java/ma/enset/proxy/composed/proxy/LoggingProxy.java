package ma.enset.proxy.composed.proxy;

public class LoggingProxy implements Iservice {
    private Iservice service;

    public LoggingProxy(Iservice service) {
        this.service = service;
    }
    @Override
    public double count(int parameter) {
        long t1 = System.currentTimeMillis();
        double result = service.count(parameter);
        long t2 = System.currentTimeMillis();
        System.out.println("temps de reponse => " + (t2 - t1) + " ms");
        return result;
    }
}