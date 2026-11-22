package ma.enset.proxy.simple.application;

import ma.enset.proxy.simple.proxy.CacheProxy;
import ma.enset.proxy.simple.proxy.Context;
import ma.enset.proxy.simple.proxy.SecurityContext;
import ma.enset.proxy.simple.proxy.SecurityProxy;

public class TestCacheProxy {
    public static void main(String[] args) {

        Context context = new Context();

        context.setService(new CacheProxy());
        context.count(6);
        context.count(3);
        context.count(6);

    }
}
