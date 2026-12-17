package ma.enset.decorator;

import ma.enset.produits.Boisson;

public class Chantilly extends DecoratorBoisson {

    public Chantilly(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + " au chantilly";
    }

    @Override
    public double count() {
        return 2 + boisson.count();
    }
}
