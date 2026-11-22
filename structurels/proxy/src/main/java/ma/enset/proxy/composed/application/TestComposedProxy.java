package ma.enset.proxy.composed.application;

import ma.enset.proxy.composed.proxy.*;


public class TestComposedProxy {
    public static void main(String[] args) {

        Context context = new Context();

        SecurityContext.role = "admin";
        context.setService(new SecurityProxy(new LoggingProxy(new CacheProxy(new ServiceImpl()))));
        context.count(6);
        context.count(2);
        context.count(6);

    }
}
