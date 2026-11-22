package ma.enset.proxy.simple.proxy;

public class SecurityProxy implements Iservice{

    private ServiceImpl service = new ServiceImpl();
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
