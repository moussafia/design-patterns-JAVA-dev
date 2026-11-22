package ma.enset.proxy.composed.proxy;

public class SecurityProxy implements Iservice {

    private Iservice service;

    public SecurityProxy(Iservice service) {
        this.service = service;
    }

    @Override
    public double count(int parameter) {
        System.out.println("---------- Security proxy-----------------");
        String role = SecurityContext.role;
        if (!role.equals("admin")) {
            throw new SecurityException("You are not allowed to access this service");
        }
        double result =  service.count(parameter);
        return result;
    }
}
