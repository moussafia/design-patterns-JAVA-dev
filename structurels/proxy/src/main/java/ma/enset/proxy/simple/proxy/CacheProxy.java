package ma.enset.proxy.simple.proxy;

import java.util.HashMap;
import java.util.Map;

public class CacheProxy implements Iservice{
    private ServiceImpl service = new ServiceImpl();
    private Map<Integer, Double> cache = new HashMap<Integer, Double>();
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
