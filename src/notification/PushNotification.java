package notification;

public class PushNotification implements INotificationService {

    @Override
    public void notify(String message, ISubscriber customer, ISubscriber rider) {
        message = "Push notification: " + message;
        customer.update(message);
        rider.update(message);
    }
    
}
