package ma.enset;


public class File extends Component {

    public File(String name) {
        super(name);
    }

    @Override
    protected void print() {
        System.out.println(tab() + "File name: " + name);
    }
}
