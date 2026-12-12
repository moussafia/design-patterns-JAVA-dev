package ma.enset.abstractFactory.familiesProduct.macFamilly;

import ma.enset.abstractFactory.abstractProduct.Button;

public class MacButton implements Button {

    @Override
    public void draw() { System.out.println("🍎 Mac button"); }

}
