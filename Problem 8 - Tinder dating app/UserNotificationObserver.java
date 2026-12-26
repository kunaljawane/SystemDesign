public class UserNotificationObserver implements NotificationObserver{
    String userId;

    public UserNotificationObserver(String userId){
        this.userId=userId;
    }

    public void update(String msg){
        System.out.println("Notification for user - "+userId+" : "+msg);
    }
}