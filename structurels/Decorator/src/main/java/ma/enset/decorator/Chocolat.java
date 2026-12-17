package ma.enset.decorator;

import ma.enset.produits.Boisson;

public class Chocolat extends DecoratorBoisson {

    public Chocolat(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + " au chocolat";
    }

    @Override
    public double count() {
        return 1.6 + boisson.count();
    }
}
