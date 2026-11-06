package ma.enset.observer.pull;

public class ObserverImpl1 implements ma.enset.observer.pull.Observer {
    @Override
    public void update(ma.enset.observer.pull.Observable observable) {
        System.out.println("************ OBS impl PULL ***************");
        if (observable instanceof ma.enset.observer.pull.ObservableImpl obs) {
            System.out.println("observer 1 PULL :" + obs.getState());
        }
        System.out.println("===================================");

    }
}
