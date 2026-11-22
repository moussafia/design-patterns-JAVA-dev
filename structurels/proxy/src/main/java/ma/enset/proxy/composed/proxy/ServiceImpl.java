package ma.enset.proxy.composed.proxy;

public class ServiceImpl implements Iservice {
    @Override
    public double count(int parameter) {
        try {
            Thread.sleep(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        double val = 32;
        return 32 * parameter;
    }
}
