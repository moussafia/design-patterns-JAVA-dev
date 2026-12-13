package ma.enset.subsystem;

public class Player {
    public void on()                { System.out.println("▶️ Player on"); }
    public void play(String movie)  { System.out.println("▶️ Playing: " + movie); }
    public void stop()              { System.out.println("⏹️ Player stopped"); }
    public void off()               { System.out.println("⏹️ Player off"); }
}
