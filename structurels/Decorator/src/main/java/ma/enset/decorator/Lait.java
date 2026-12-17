package ma.enset.decorator;

import ma.enset.produits.Boisson;

public class Lait extends DecoratorBoisson {

    public Lait(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + " au Lait";
    }

    @Override
    public double count() {
        return 2 + boisson.count();
    }
}
