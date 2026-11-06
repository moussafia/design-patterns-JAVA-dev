package ma.enset.observer.push;

public interface Observable {
    public void subscribe(ma.enset.observer.push.Observer observer);
    public void unsubscribe(ma.enset.observer.push.Observer observer);
    public void notifyObservers();
}
