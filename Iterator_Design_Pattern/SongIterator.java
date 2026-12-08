import java.util.*;

class SongIterator implements Iterator<String>{

    ArrayList<String> songList = new ArrayList<>();
    int idx=0;

    SongIterator(ArrayList<String> songList){
        this.songList=songList;
    }
    
    @Override
    public boolean hasNext(){
        return idx<songList.size();
    }

    @Override
    public String next(){
        return songList.get(idx++);
    }

}