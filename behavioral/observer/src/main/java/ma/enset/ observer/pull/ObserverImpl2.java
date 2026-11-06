package ma.enset.observer.pull;

import java.util.ArrayList;
import java.util.List;

public class ObserverImpl2 implements ma.enset.observer.pull.Observer {
    List<Integer> stateHistory = new ArrayList<Integer>();
    @Override
    public void update(ma.enset.observer.pull.Observable observable) {
        if (observable instanceof ma.enset.observer.pull.ObservableImpl obs) {
            stateHistory.add(obs.getState());

        }
        int sum = stateHistory.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Moyenne ObserverImpl2 PULL :" + sum/stateHistory.size());
    }
}
