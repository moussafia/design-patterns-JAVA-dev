package ma.enset.proxy.composed.proxy;

import java.util.HashMap;
import java.util.Map;

public class CacheProxy implements Iservice {
    private Iservice service;

    private Map<Integer, Double> cache = new HashMap<Integer, Double>();

    public CacheProxy(Iservice service) {
        this.service = service;
    }
    @Override
    public double count(int parameter) {
        if (cache.containsKey(parameter)) {
            System.out.println("???????????? From cache ??????????????");
            return cache.get(parameter);
        }
        System.out.println("???????????? Create new result into cache ??????????????");
        double result = service.count(parameter);
        cache.put(parameter, result);
        return result;
    }
}
