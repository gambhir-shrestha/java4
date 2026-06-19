class Song {
    protected String title;
    protected String artist;
    
    public Song(String title, String artist) {
        this.title = title;
        this.artist = artist;
    }
    
    public void play() {
        System.out.println("Playing: " + title + " by " + artist);
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getArtist() {
        return artist;
    }
}

class PopSong extends Song {
    private String danceability;
    
    public PopSong(String title, String artist, String danceability) {
        super(title, artist);
        this.danceability = danceability;
    }
    
    @Override
    public void play() {
        System.out.println("🎵 POP: " + title + " by " + artist);
        System.out.println("   Danceability: " + danceability);
        System.out.println("   *Catchy chorus playing*");
    }
}

class RockSong extends Song {
    private String guitarSolo;
    
    public RockSong(String title, String artist, String guitarSolo) {
        super(title, artist);
        this.guitarSolo = guitarSolo;
    }
    
    @Override
    public void play() {
        System.out.println("🎸 ROCK: " + title + " by " + artist);
        System.out.println("   Guitar Solo: " + guitarSolo);
        System.out.println("   *Distorted power chords*");
    }
}
class JazzSong extends Song {
    private String instruments;
    
    public JazzSong(String title, String artist, String instruments) {
        super(title, artist);
        this.instruments = instruments;
    }
    
    @Override
    public void play() {
        System.out.println("🎷 JAZZ: " + title + " by " + artist);
        System.out.println("   Instruments: " + instruments);
        System.out.println("   *Smooth saxophone melody*");
    }
}

public class MusicApp {
    public static void main(String[] args) {
        Song[] playlist = {
            new PopSong("Blinding Lights", "The Weeknd", "High"),
            new RockSong("Bohemian Rhapsody", "Queen", "Epic"),
            new JazzSong("Take Five", "Dave Brubeck", "Sax, Piano, Drums")
        };
        
        System.out.println("🎵 Music Player Playlist 🎵\n");
        for (Song song : playlist) {
            song.play();
            System.out.println();
        }
    }
}