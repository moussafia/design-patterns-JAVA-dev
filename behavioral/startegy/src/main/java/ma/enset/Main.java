package ma.enset;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)
            throws ClassNotFoundException, InstantiationException, IllegalAccessException, NoSuchMethodException, InvocationTargetException {

        Context context = new Context();
        Scanner scanner = new Scanner(System.in);
        Map<String, Strategy> strategies = new HashMap<>();
        while (true){
            System.out.print("Enter le nom de strategy: ");
            String str = scanner.nextLine();
            Strategy strategy = strategies.get(str);
            if (strategy == null){
                System.out.println("Creation nouvelle objet strategyImpl"+str);
                 strategy = (Strategy) Class.forName("ma.enset.StrategyImpl"+str).getConstructor().newInstance();
                 strategies.put(str, strategy);
            }
            context.setStrategy(strategy);
            context.effectuerOperation();
        }
    }
}