package ma.enset.computer;

public class Tv implements Hdmi{

    @Override
    public void view(byte[] bt) {
        String s = new String(bt);
        System.out.println("**************** TV **************");
        System.out.println(s);
        System.out.println("**************** TV **************");
    }
}
