
class DVDPlayer {
    void on() {
        System.out.println("DVD Player is ON");
    }

    void play() {
        System.out.println("DVD is playing");
    }
}

class Projector {
    void on() {
        System.out.println("Projector is ON");
    }
}

class SoundSystem {
    void on() {
        System.out.println("Sound System is ON");
    }
}

class HomeTheaterFacade {
    DVDPlayer dvd = new DVDPlayer();
    Projector projector = new Projector();
    SoundSystem sound = new SoundSystem();

    void watchMovie() {
        System.out.println("Starting Home Theater...");
        projector.on();
        sound.on();
        dvd.on();
        dvd.play();
    }
}

public class Main {
    public static void main(String[] args) {
        HomeTheaterFacade home = new HomeTheaterFacade();

        home.watchMovie();
    }
}
