package ma.enset;

public abstract class Component {
    protected String name;
    protected int level;

    public Component(String name) {
        this.name = name;
    }

    protected abstract void print();

    public String tab(){
        String tab = "";
        for (int i = 0; i < level; i++){
            tab += "\t";
        }
        return tab;
    }

}
