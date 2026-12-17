package ma.enset.decorator;

import ma.enset.produits.Boisson;

public class Vanilla extends DecoratorBoisson {

    public Vanilla(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + " au vanilla";
    }

    @Override
    public double count() {
        return 3 + boisson.count();
    }
}
