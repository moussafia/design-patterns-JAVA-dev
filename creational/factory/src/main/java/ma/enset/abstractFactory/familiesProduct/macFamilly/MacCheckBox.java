package ma.enset.abstractFactory.familiesProduct.macFamilly;

import ma.enset.abstractFactory.abstractProduct.CheckBox;

public class MacCheckBox implements CheckBox {
    @Override
    public void draw() { System.out.println("🍎 Mac checkbox"); }

}
