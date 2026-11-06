package ma.enset.observer.push;

@FunctionalInterface
public interface Observer {
    public void update(int state);
}
