package ma.enset.abstractFactory.abstractFactory;

import ma.enset.abstractFactory.abstractProduct.Button;
import ma.enset.abstractFactory.abstractProduct.CheckBox;
import ma.enset.abstractFactory.familiesProduct.macFamilly.MacButton;
import ma.enset.abstractFactory.familiesProduct.macFamilly.MacCheckBox;

//Concrete factories (one per family)
public class MacFactory implements GuiFactory{
    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public CheckBox createCheckBox() {
        return new MacCheckBox();
    }
}
