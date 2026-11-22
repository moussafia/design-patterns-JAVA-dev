package ma.enset.proxy.simple.application;

import ma.enset.proxy.simple.proxy.Context;
import ma.enset.proxy.simple.proxy.LoggingProxy;

public class TestLoggingProxy {
    public static void main(String[] args) {

        Context context = new Context();

        context.setService(new LoggingProxy());
        context.count(6);
    }

}
