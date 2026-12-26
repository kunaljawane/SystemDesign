import java.util.*;

public class NotificationService{
    private HashMap<String, NotificationObserver> obList = new HashMap<>();
    private static NotificationService instance;
    private NotificationService(){

    }

    public static NotificationService getInstance(){
        if(instance == null){
            instance = new NotificationService();
        }
        return instance;
    }

    public void registerObserver(String userId,NotificationObserver obs){
        obList.putIfAbsent(userId, obs);
    }

    public void removeObserver(String userId){
        obList.remove(userId);
    }

    public void notifyUser(String userId,String msg){
        NotificationObserver obs = obList.get(userId);
        obs.update(msg);
    }

    public void notifyAll(String msg){
        for(NotificationObserver obs : obList.values()){
            obs.update(msg);
        }
    }
    
}