package ma.enset.observer.pull;

import java.util.ArrayList;
import java.util.List;

public class ObservableImpl implements ma.enset.observer.pull.Observable {

    private List<ma.enset.observer.pull.Observer> observers = new ArrayList<ma.enset.observer.pull.Observer>();
    private int state = 10;
    @Override
    public void subscribe(ma.enset.observer.pull.Observer observer) {
        observers.add(observer);
    }

    @Override
    public void unsubscribe(ma.enset.observer.pull.Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        observers.forEach(o -> o.update(this));
    }

    public void setState(int state) {
        this.state = state;
        notifyObservers();
    }

    public int getState() {
        return state;
    }
}
