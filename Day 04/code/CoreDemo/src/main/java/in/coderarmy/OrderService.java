package in.saurabhyadav;

import in.saurabhyadav.notification.EmailService;
import in.saurabhyadav.notification.NotificationService;
import in.saurabhyadav.notification.PopUpNotificationService;
import in.saurabhyadav.notification.SmsService;

public class OrderService {

    NotificationService notification;

    public OrderService(NotificationService notification) {
        this.notification = notification;
    }

    public OrderService() {
        
    }

    public void placeOrder() {
        System.out.println("Order placed");
        // actual business logic..
        notification.sendNotification();
    }

    public void setNotification(NotificationService notification) {
        this.notification = notification;
    }
}
