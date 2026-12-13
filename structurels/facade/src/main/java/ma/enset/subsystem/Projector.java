package ma.enset.subsystem;

public class Projector {
    public void on()                 { System.out.println("📽️ Projector on"); }
    public void setInput(String src) { System.out.println("📽️ Projector input: " + src); }
    public void off()                { System.out.println("📽️ Projector off"); }
}
