package ma.enset.produits;

import java.util.stream.Stream;

public abstract class Boisson {

    protected String description;

    public String getDescription() {
        return description;
    }

    public abstract double count();
}
