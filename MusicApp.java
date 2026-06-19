class Song {
    String title;
    String artist;

    Song(String title, String artist) {
        this.title = title;
        this.artist = artist;
    }

    void play() {
        System.out.println("Playing song: " + title + " by " + artist);
    }
}

class PopSong extends Song {
    PopSong(String title, String artist) {
        super(title, artist);
    }

    void play() {
        System.out.println("Playing pop hit: " + title + " by " + artist + " - catchy beat dropping!");
    }
}

class RockSong extends Song {
    RockSong(String title, String artist) {
        super(title, artist);
    }

    void play() {
        System.out.println("Playing rock track: " + title + " by " + artist + " - guitars turned up loud!");
    }
}

class JazzSong extends Song {
    JazzSong(String title, String artist) {
        super(title, artist);
    }

    void play() {
        System.out.println("Playing jazz tune: " + title + " by " + artist + " - smooth saxophone vibes.");
    }
}

public class MusicApp {
    public static void main(String[] args) {
        Song[] playlist = new Song[3];
        playlist[0] = new PopSong("Sunny Days", "Maya Pop");
        playlist[1] = new RockSong("Thunder Road", "The Rockers");
        playlist[2] = new JazzSong("Midnight Blue", "Jazz Trio");

        for (int i = 0; i < playlist.length; i++) {
            playlist[i].play();
        }
    }
}
