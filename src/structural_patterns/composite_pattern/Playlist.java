package structural_patterns.composite_pattern;
import java.util.ArrayList;
public class Playlist implements IComponent{
    public String playlistName;
    public ArrayList<IComponent> playlist= new ArrayList<IComponent>();
    public float speed = 1;
    public Playlist(String playlistName){
        this.playlistName=playlistName;
    }

    public void add(IComponent component){
        this.playlist.add(component);}
    @Override
    public void play(){
        for(IComponent component : playlist) {
            component.play();
        }
    }
    @Override
    public void setPlaybackSpeed(float Speed) {
        this.speed = Speed;
    }

    @Override
    public String getName(){

        return this.playlistName;
    }
}