package ma.enset.proxy.composed.proxy;

public class SecurityContext {
    public static String username = "";
    public static String password = "";
    public static String role = "";
    public SecurityContext(String username, String password, String role) {
        SecurityContext.username = username;
        SecurityContext.password = password;
        SecurityContext.role = role;
    }
}
