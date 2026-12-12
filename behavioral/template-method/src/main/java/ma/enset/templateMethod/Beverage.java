package ma.enset.templateMethod;

abstract class Beverage {
    public final void prepare() {
        boilWater();
        brew();
        pourInCup();
        if (customerWantsCondiments()){  // 🪝 hook decides
            addCondiments();
        }
    }

    // Common steps (written once)
    private void boilWater() { System.out.println("1. Boil water"); }
    private void pourInCup() { System.out.println("3. Pour in cup"); }


    // Varying steps (children implement them)
    protected abstract void brew();
    protected abstract void addCondiments();

    // 🪝 HOOK: default = yes, a child can override
    protected boolean customerWantsCondiments(){
        return true;
    }
}
