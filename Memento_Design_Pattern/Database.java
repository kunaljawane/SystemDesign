
import java.util.HashMap;

//originator object 
public class Database{
    public HashMap<String,String> db = new HashMap<>();

    public void insert(String key,String value){
        db.put(key, value);
        System.out.println("Inserted - "+key+" "+value);
    }

    public void update(String key,String value){
        db.put(key, value);
        System.out.println("Updated - "+key+" "+value);
    }

    public void remove(String key){
        String value = db.get(key);
        db.remove(key);
        System.out.println("Removed - "+key+" "+value);
    }

    public DatabaseMemento createMemento(){
        System.out.println("Creating database backup");
        return new DatabaseMemento(db);
    }

    void restoreMemento(DatabaseMemento dbm){
    db = new HashMap<>(dbm.getState());
    System.out.println("Database restored from backup");
}

    void displayDb(){
        if(db.isEmpty()){
            System.out.println("Database Empty");
            return;
        }
        System.out.println(db);
    }


}