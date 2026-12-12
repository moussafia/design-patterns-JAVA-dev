package ma.enset.templateMethod;

//
public class BlackCoffee extends Beverage{
    @Override protected void brew()          { System.out.println("2. Brew the coffee"); }
    @Override protected void addCondiments() { System.out.println("4. Add sugar and milk"); }

    @Override
    protected boolean customerWantsCondiments() { return false; }   // no condiments
}
