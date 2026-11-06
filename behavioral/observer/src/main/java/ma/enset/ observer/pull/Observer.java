package ma.enset.observer.pull;

@FunctionalInterface
public interface Observer {
    public void update(ma.enset.observer.pull.Observable state);
}
