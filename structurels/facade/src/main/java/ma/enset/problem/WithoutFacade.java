package ma.enset.problem;

import ma.enset.subsystem.*;

public class WithoutFacade {
    public static void main(String[] args) {
        Lights lights = new Lights();
        Screen screen = new Screen();
        Projector projector = new Projector();
        SoundSystem sound = new SoundSystem();
        Player player = new Player();

        System.out.println("--- Get ready to watch ---");
        lights.dim(10);
        screen.down();
        projector.on();
        projector.setInput("player");
        sound.on();
        sound.setVolume(20);
        player.on();
        player.play("inception");

        System.out.println("--- Shutting down ---");
        player.stop();
        player.off();
        sound.off();
        projector.off();
        screen.up();
        lights.on();


    }
}
