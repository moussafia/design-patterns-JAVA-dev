package ma.enset.abstractFactory.familiesProduct.windowsFamilly;

import ma.enset.abstractFactory.abstractProduct.Button;

public class WindowsButton implements Button {

    @Override
    public void draw() { System.out.println("🪟 Windows button"); }

}
