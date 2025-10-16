package notification;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class NotificationServiceCollection implements Iterable<INotificationService> {
    private List<INotificationService> services;

    public NotificationServiceCollection() {
        this.services = new ArrayList<>();
    }

    public void add(INotificationService service) {
        services.add(service);
    }

    @Override
    public Iterator<INotificationService> iterator() {
        return services.iterator();
    }
    
}
