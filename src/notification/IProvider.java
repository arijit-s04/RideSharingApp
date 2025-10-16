package notification;

public interface IProvider {
    void informSubs(String message, NotificationServiceCollection services);
}
