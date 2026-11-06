package ma.enset.observer.push;

public class ObserverImpl1 implements ma.enset.observer.push.Observer {
    @Override
    public void update(int state) {
        System.out.println("************ ObserverImpl1 ***************");
        System.out.println("observer 1 :" + state);
        System.out.println("===================================");

    }
}
