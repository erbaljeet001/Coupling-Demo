import LooseCoupling.EmailNotificationService;
import LooseCoupling.NotificationService;
import LooseCoupling.SMSNotificationService;
import TightCoupling.UserService;

public class AppMain {
    public static void main(String[] args)
    {    // Tight
        UserService userService=new UserService();
        userService.notifyUser("Order placed");
        // loose
//        NotificationService emailNotificationService= new EmailNotificationService();
        NotificationService smsService= new SMSNotificationService();
        LooseCoupling.UserService userServiceloose= new LooseCoupling.UserService(smsService);
        userServiceloose.notifyUser("order proceed");


    }
}
