package ma.enset.observer.push;

import java.util.ArrayList;
import java.util.List;

public class ObservableImpl implements ma.enset.observer.push.Observable {

    private List<ma.enset.observer.push.Observer> observers = new ArrayList<ma.enset.observer.push.Observer>();
    private int state = 10;
    @Override
    public void subscribe(ma.enset.observer.push.Observer observer) {
        observers.add(observer);
    }

    @Override
    public void unsubscribe(ma.enset.observer.push.Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        observers.forEach(o -> o.update(state));
    }

    public void setState(int state) {
        this.state = state;
        notifyObservers();
    }
}
