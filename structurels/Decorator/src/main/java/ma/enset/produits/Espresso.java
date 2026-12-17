package ma.enset.produits;

public class Espresso extends Boisson{


    public Espresso() {

        description = "Espresso";
    }

    @Override
    public double count() {
        return 12.5;
    }
}
