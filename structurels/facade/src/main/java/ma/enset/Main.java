package ma.enset;

import ma.enset.facade.HomeCinemaFacade;
import ma.enset.subsystem.*;

public class Main {
    public static void main(String[] args) {

        HomeCinemaFacade cinema = new HomeCinemaFacade(
                new Lights(), new Screen(), new Projector(),
                new SoundSystem(), new Player()
        );

        cinema.watchMovie("Inception");
        cinema.endMovie();

    }
}