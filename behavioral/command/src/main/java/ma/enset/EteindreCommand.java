package ma.enset;

// ConcreteCommand : éteindre
public class EteindreCommand implements ICommand{

    private final Lampe lampe;

    public EteindreCommand(Lampe lampe) {
        this.lampe = lampe;
    }

    @Override
    public void execute() {
        lampe.eteindre();
    }

    @Override
    public void annuler() {
        lampe.allumer();
    }
}
