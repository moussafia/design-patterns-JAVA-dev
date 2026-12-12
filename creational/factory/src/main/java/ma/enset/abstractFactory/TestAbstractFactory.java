package ma.enset.abstractFactory;

import ma.enset.abstractFactory.abstractFactory.GuiFactory;
import ma.enset.abstractFactory.abstractFactory.MacFactory;
import ma.enset.abstractFactory.client.Application;

public class TestAbstractFactory {
    public static void main(String[] args) {
        GuiFactory macFactory = new MacFactory();  // 👈 the ONLY line that chooses the family
        Application app = new Application(macFactory);
        app.render();

    }
}
