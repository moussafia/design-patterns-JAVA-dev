package ma.enset.proxy.simple.proxy;

import java.security.Provider;

public class Proxy implements Iservice{

    private ServiceImpl service = new ServiceImpl();

    @Override
    public double count(int parameter) {
        System.out.println("before proxy");
        double result =  service.count(parameter);
        System.out.println("after proxy");

        return result;
    }
}
