package ma.enset.proxy.simple.application;

import ma.enset.proxy.simple.proxy.Context;
import ma.enset.proxy.simple.proxy.Proxy;
import ma.enset.proxy.simple.proxy.ServiceImpl;

public class TestSimpleProxy {
    public static void main(String[] args) {
        Context context = new Context();
        context.setService(new Proxy());
        context.count(6);
    }
}
