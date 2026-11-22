package ma.enset;

public class AugmenterLuminositeCommande implements ICommand{

    private final Lampe lampe;
    private final int pas;
    private int ancienneLuminosite;

    public AugmenterLuminositeCommande(Lampe lampe, int pas) {
        this.lampe = lampe;
        this.pas = pas;
    }

    @Override
    public void execute() {

        ancienneLuminosite = lampe.getLuminosity();
        lampe.setLuminosity(pas);
    }

    @Override
    public void annuler() {
        lampe.setLuminosity(ancienneLuminosite);
    }
}
