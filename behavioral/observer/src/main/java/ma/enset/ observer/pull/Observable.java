package ma.enset.observer.pull;

public interface Observable {
    public void subscribe(ma.enset.observer.pull.Observer observer);
    public void unsubscribe(ma.enset.observer.pull.Observer observer);
    public void notifyObservers();
}
