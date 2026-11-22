package ma.enset;

import java.util.ArrayDeque;
import java.util.Deque;

// Invoker : ne connaît que ICommande
public class Telecommande {

    private final Deque<ICommand> history = new ArrayDeque<>();

    void appuyer(ICommand command) {
        history.push(command);
        command.execute();
    }

    void annulerDerniere(){
        if(history.isEmpty()) return;
        history.pop().annuler();
    }
}
