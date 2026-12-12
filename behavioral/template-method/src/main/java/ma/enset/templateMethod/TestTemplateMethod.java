package ma.enset.templateMethod;

public class TestTemplateMethod {

    public static void main(String[] args) {
        Beverage tea = new Tea();
        tea.prepare();

        System.out.println("=================================================");
        Beverage coffee = new Coffee();
        coffee.prepare();

        System.out.println("=================================================");
        Beverage blackCoffee = new BlackCoffee();
        blackCoffee.prepare();
    }
}
