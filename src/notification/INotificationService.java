package notification;

public interface INotificationService {
    void notify(String message, ISubscriber customer, ISubscriber rider);
}
