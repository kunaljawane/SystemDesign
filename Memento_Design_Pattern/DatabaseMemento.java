//memento
import java.util.HashMap;

public class DatabaseMemento{
    public HashMap<String,String> dbm;

   DatabaseMemento(HashMap<String,String> dbm){
    this.dbm = new HashMap<>(dbm);
}

    HashMap<String,String> getState(){
        return dbm;
    }



}