package ma.enset;

import ma.enset.observer.push.ObservableImpl;
import ma.enset.observer.push.Observer;
import ma.enset.observer.push.ObserverImpl1;
import ma.enset.observer.push.ObserverImpl2;

public class Main {
    public static void main(String[] args) {

        /** PUSH
        ObservableImpl observable = new ObservableImpl();
        Observer o1 = new ObserverImpl1();
        Observer o2 = new ObserverImpl2();
        observable.subscribe(o1);
        observable.subscribe(o2);
        observable.setState(60);
        observable.setState(30);
        observable.unsubscribe(o2);
        observable.setState(40);

        observable.subscribe((newstate) ->{
            System.out.println("***************observerImpl3*******************");
            System.out.println("oberver 3 : " + newstate *Math.cos(newstate));
        });

        observable.setState(40);

**/

        /*
       PUll
         ***/


        ma.enset.observer.pull.ObservableImpl observable = new ma.enset.observer.pull.ObservableImpl();
        ma.enset.observer.pull.Observer o1 = new ma.enset.observer.pull.ObserverImpl1();
        ma.enset.observer.pull.Observer o2 = new ma.enset.observer.pull.ObserverImpl2();
        observable.subscribe(o1);
        observable.subscribe(o2);
        observable.setState(60);
        observable.setState(30);
        observable.unsubscribe(o2);
        observable.setState(40);

        observable.subscribe((obs) ->{
            System.out.println("***************observerImpl3*******************");
            if (obs instanceof ma.enset.observer.pull.ObservableImpl o) {
                System.out.println("oberver 3 PULL : " + o.getState() *Math.cos(o.getState()));

            }
        });

        observable.setState(40);

    }
}