package notification;

public class EmailNotification implements INotificationService {

    @Override
    public void notify(String message, ISubscriber customer, ISubscriber rider) {
        message = "Email notification: " + message;
        customer.update(message);
        rider.update(message);
    }
    
}
