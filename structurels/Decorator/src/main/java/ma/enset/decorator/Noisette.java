package ma.enset.decorator;

import ma.enset.produits.Boisson;

public class Noisette extends DecoratorBoisson {

    public Noisette(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + " au noisette";
    }

    @Override
    public double count() {
        return 2.5 + boisson.count();
    }
}
