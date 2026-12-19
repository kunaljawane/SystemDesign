
import java.util.*;

public class PlayList {

    ArrayList<Song> list = new ArrayList<>();
    String name;

    public PlayList(String name) {
        this.name = name;
    }
   

    public ArrayList<Song> getList() {
        return list;
    }

    public void setList(ArrayList<Song> list) {
        this.list = list;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public void addSong(Song song){
        list.add(song);
    }

    public void playAll(IOutputDevice device){
        for(Song song:list){
            AudioEngine.play(device, song);
        }
    }

}
