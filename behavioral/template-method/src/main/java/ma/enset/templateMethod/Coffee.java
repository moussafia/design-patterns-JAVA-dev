package ma.enset.templateMethod;

public class Coffee extends Beverage {
    @Override
    protected void brew() {
        System.out.println("2. Brew the coffee");
    }

    @Override
    protected void addCondiments() {
        System.out.println("3. add sugar and milk");
    }
}
