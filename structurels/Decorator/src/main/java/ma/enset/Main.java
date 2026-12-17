package ma.enset;

import ma.enset.decorator.Chantilly;
import ma.enset.decorator.Chocolat;
import ma.enset.decorator.Noisette;
import ma.enset.decorator.Vanilla;
import ma.enset.produits.Boisson;
import ma.enset.produits.Espresso;

public class Main {
    public static void main(String[] args) {

        Boisson boisson = new Espresso();
        System.out.println(boisson.getDescription());
        System.out.println(boisson.count());

        System.out.println("-----------------");

        boisson = new Noisette(boisson);

        System.out.println(boisson.getDescription());
        System.out.println(boisson.count());

        System.out.println("-----------------");

        boisson = new Noisette(new Chantilly(new Chocolat(new Vanilla(boisson))));

        System.out.println(boisson.getDescription());
        System.out.println(boisson.count());
    }
}