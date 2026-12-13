package ma.enset.facade;

import ma.enset.subsystem.*;

public class HomeCinemaFacade {
    private final Lights lights;
    private final Screen screen;
    private final Projector projector;
    private final SoundSystem sound;
    private final Player player;

    public HomeCinemaFacade(Lights lights, Screen screen, Projector projector, SoundSystem sound, Player player) {
        this.lights = lights;
        this.screen = screen;
        this.projector = projector;
        this.sound = sound;
        this.player = player;
    }


    // Simple method 1
    public void watchMovie(String movieName) {
        System.out.println("--- Get ready to watch ---");
        lights.dim(10);
        screen.down();
        projector.on();
        projector.setInput("player");
        sound.on();
        sound.setVolume(20);
        player.on();
        player.play(movieName);
    }

    // Simple method 2
    public void endMovie() {
        System.out.println("--- Shutting down ---");
        player.stop();
        player.off();
        sound.off();
        projector.off();
        screen.up();
        lights.on();
    }
}
