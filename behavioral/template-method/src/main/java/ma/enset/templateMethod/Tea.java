package ma.enset.templateMethod;

public class Tea extends Beverage {
    @Override
    protected void brew() {
        System.out.println("2. Steep the tea bag");
    }

    @Override
    protected void addCondiments() {
        System.out.println("3. add lemon");
    }
}
