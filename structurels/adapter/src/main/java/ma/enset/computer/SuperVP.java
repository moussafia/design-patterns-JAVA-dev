package ma.enset.computer;

public class SuperVP implements Vga, Hdmi{

    @Override
    public void print(String message) {
        System.out.println("------------------ Super VP VGA -------------------");
        System.out.println(message);
        System.out.println("------------------ Super VP VGA -------------------");
    }

    @Override
    public void view(byte[] bt) {
        String s = new String(bt);
        System.out.println("**************** Super VP HDMI **************");
        System.out.println(s);
        System.out.println("**************** Super VP HDMI **************");
    }
}
