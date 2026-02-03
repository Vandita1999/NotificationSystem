package repository;

import model.Notification;
import model.NotificationStatus;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class InMemoryNotificationStore {
    private final ConcurrentMap<String, Notification> notificationById = new ConcurrentHashMap<>();

    private final ConcurrentMap<String, List<Notification>> notificationByEventId = new ConcurrentHashMap<>();

    public List<Notification> findByEventId(String eventId) {
        return notificationByEventId.get(eventId);
    }

    public Notification findById(String id) {
        return notificationById.get(id);
    }



    public void updateStatus(String id, NotificationStatus status) {
        Notification notification = notificationById.get(id);
        notification.setStatus(status);

    }

    public void save(Notification notification) {

    }
 }
