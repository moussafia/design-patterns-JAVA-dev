package ma.enset.abstractFactory.familiesProduct.windowsFamilly;

import ma.enset.abstractFactory.abstractProduct.CheckBox;

public class WindowsCheckBox implements CheckBox {
    @Override
    public void draw() { System.out.println("🪟 Windows checkbox"); }

}
