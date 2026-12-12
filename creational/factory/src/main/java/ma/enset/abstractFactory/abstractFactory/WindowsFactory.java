package ma.enset.abstractFactory.abstractFactory;

import ma.enset.abstractFactory.abstractProduct.Button;
import ma.enset.abstractFactory.abstractProduct.CheckBox;
import ma.enset.abstractFactory.familiesProduct.windowsFamilly.WindowsButton;
import ma.enset.abstractFactory.familiesProduct.windowsFamilly.WindowsCheckBox;

//Concrete factories (one per family)
public class WindowsFactory implements GuiFactory{
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public CheckBox createCheckBox() {
        return new WindowsCheckBox();
    }
}
