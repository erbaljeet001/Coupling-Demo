package TightCoupling;

public class UserService {
    NotificationService notification=new NotificationService();
     public void notifyUser(String message)
     {
        notification.send(" Notification is Hello!");
     }

}
