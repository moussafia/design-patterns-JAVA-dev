package ma.enset;


//concrete command: allumer
public class AllumerCommand implements ICommand {

    private final Lampe lampe;

    public AllumerCommand(Lampe lampe) {
        this.lampe = lampe;
    }

    @Override
    public void execute() {
        lampe.allumer();
    }

    @Override
    public void annuler() {
        lampe.eteindre();
    }
}
