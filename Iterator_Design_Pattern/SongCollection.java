import java.util.*;

public class SongCollection implements Iterable<String>{

    ArrayList<String> songList = new ArrayList<>();

    public void addSong(String song){
        songList.add(song);
    }

    
    @Override
    public Iterator<String> getIterator(){
        return new SongIterator(songList);
    }

}