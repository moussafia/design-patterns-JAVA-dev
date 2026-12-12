package ma.enset.abstractFactory.client;

import ma.enset.abstractFactory.abstractFactory.GuiFactory;
import ma.enset.abstractFactory.abstractProduct.Button;
import ma.enset.abstractFactory.abstractProduct.CheckBox;

//Client
public class Application {

    private final Button button;
    private final CheckBox checkBox;

    public Application(GuiFactory guiFactory) {
        button = guiFactory.createButton();
        checkBox = guiFactory.createCheckBox();
    }

    void render(){
        button.draw();
        checkBox.draw();
    }

}
