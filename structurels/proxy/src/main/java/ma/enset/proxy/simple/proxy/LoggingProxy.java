package ma.enset.proxy.simple.proxy;

public class LoggingProxy implements Iservice{
    private ServiceImpl service = new ServiceImpl();

    @Override
    public double count(int parameter) {
        long t1 = System.currentTimeMillis();
        double result = service.count(parameter);
        long t2 = System.currentTimeMillis();
        System.out.println("temps de reponse => " + (t2 - t1) + " ms");
        return result;
    }
}