
import java.util.*;

public class PlayListManager{

    
    public static HashMap<String, PlayList> listMap = new HashMap<>();

    public static PlayListManager instance;

    private PlayListManager() {
    }

    public static PlayListManager getInstance(){
        if(instance==null){
            instance = new PlayListManager();
        }
        return instance;
    }


    public PlayList createPlayList(String name){
        PlayList list = new PlayList(name);
        listMap.put(name,list);
        return list;
    }

    public PlayList getPlayList(String name){
        return listMap.get(name);
    }

    public void addToPlayList(PlayList list , Song song){
        String name = list.getName();
        listMap.forEach((key,val)->{
            if(key.equals(name)){
                val.addSong(song);
            }
        });

    }

    


}