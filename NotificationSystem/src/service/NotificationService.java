package service;

import channel.NotificationChannel;
import model.Notification;
import model.NotificationStatus;
import repository.ChannelRegistery;
import repository.InMemoryNotificationStore;

public class NotificationService {

    private final ChannelRegistery channelRegistery;
    private InMemoryNotificationStore notificationRepository;

    public NotificationService(InMemoryNotificationStore notificationService) {
        this.notificationRepository = notificationService;
        this.channelRegistery = new ChannelRegistery();
    }

    public void notifyUser(String userId,String eventId) {

        String subject = "Order Placed";
        String content = "Your order id abc123 is successfully placed";


        for(NotificationChannel channel :  channelRegistery.getAllChannels()){
            Notification notification = new Notification();
            notification.setUserId();
            notification.setEventId();
            notification.setChannelType();
            notification.setStatus();
            notification.setCreatedAt();
            notification.setSubject();

            notificationRepository.save(notification);

            try {
                channel.send(notification);
                notificationRepository.updateStatus(notification.getId(), NotificationStatus.SENT);
            } catch {
                notificationRepository.updateStatus(notification.getId(), NotificationStatus.FAILED);
            }

        }






    }
}
