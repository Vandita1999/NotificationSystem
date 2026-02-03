package channel;

import model.ChannelType;
import model.Notification;

public interface NotificationChannel {
    ChannelType getChannelType();
    void send(Notification notification);
}
