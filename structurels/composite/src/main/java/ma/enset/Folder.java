package ma.enset;

import java.util.ArrayList;
import java.util.List;

public class Folder extends Component{

    List<Component> children = new ArrayList<Component>();
    public Folder(String name) {
        super(name);
    }

    @Override
    protected void print() {
        System.out.println(tab() + "Folder: " + name);
        for (Component child : children) {
            child.print();
        }
    }

    public Component addChild(Component child) {
        child.level = level + 1;
        children.add(child);
        return child;
    }
}
