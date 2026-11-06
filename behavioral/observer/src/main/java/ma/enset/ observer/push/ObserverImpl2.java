package ma.enset.observer.push;

import java.util.ArrayList;
import java.util.List;

public class ObserverImpl2 implements ma.enset.observer.push.Observer {
    List<Integer> stateHistory = new ArrayList<Integer>();
    @Override
    public void update(int state) {
        stateHistory.add(state);
        int sum = stateHistory.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Moyenne ObserverImpl2 :" + sum/stateHistory.size());
    }
}
