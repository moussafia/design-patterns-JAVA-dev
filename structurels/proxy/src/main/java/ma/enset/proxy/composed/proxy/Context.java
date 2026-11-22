package ma.enset.proxy.composed.proxy;

public class Context {
    private Iservice service;

    public void count(int parameter){
        System.out.println("================================");
        double result = service.count(parameter);
        System.out.println(result);
        System.out.println("================================");
    }

    public void setService(Iservice service) {
        this.service = service;
    }
}
