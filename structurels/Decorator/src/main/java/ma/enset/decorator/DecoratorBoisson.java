package ma.enset.decorator;

import ma.enset.produits.Boisson;

public abstract class DecoratorBoisson extends Boisson {

    protected Boisson boisson;
    public DecoratorBoisson(Boisson boisson) {
        this.boisson = boisson;
    }
}
