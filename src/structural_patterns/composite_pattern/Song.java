package structural_patterns.composite_pattern;

public class Song implements IComponent {
    public String songName;
    public String artist;
    public float speed = 1; // Default playback speed
    public Song(String songName, String artist ) {
        this.songName = songName;
        this.artist = artist;
    }

    public String getArtist(){
        return this.artist;
    }

    @Override
    public void play() {
        System.out.println("Play " + artist + " - " + songName + ", Speed: " + speed);
    }

    @Override
    public void setPlaybackSpeed(float Speed) {
        this.speed=Speed;
    }

    @Override
    public String getName() {
        return this.songName;
    }
}
