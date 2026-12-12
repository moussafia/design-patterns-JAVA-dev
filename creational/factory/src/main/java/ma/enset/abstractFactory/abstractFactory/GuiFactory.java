package ma.enset.abstractFactory.abstractFactory;

import ma.enset.abstractFactory.abstractProduct.Button;
import ma.enset.abstractFactory.abstractProduct.CheckBox;

//Abstract Factory
public interface GuiFactory {
    Button createButton();
    CheckBox createCheckBox();
}
