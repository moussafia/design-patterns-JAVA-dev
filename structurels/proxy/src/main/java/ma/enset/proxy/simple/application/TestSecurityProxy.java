package ma.enset.proxy.simple.application;

import ma.enset.proxy.simple.proxy.Context;
import ma.enset.proxy.simple.proxy.Proxy;
import ma.enset.proxy.simple.proxy.SecurityContext;
import ma.enset.proxy.simple.proxy.SecurityProxy;

public class TestSecurityProxy {

    public static void main(String[] args) {

        Context context = new Context();

        SecurityContext.role = "admin";
        context.setService(new SecurityProxy());
        context.count(6);
    }
}
