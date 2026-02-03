package repository;

import channel.NotificationChannel;
import model.ChannelType;

import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;

public class ChannelRegistery {

    private final Map<ChannelType, NotificationChannel> channels = new EnumMap<ChannelType, Notification>(ChannelType.class);

    public void register(NotificationChannel channel) {
        channels.put(channel.getType(),channel);


    }

    public Optional<NotificationChannel> get(ChannelType channelType) {
        return Optional.ofNullable(channels.get(channelType));
    }

    public Collection<NotificationChannel> getAllChannels() {
        return channels.values();
    }
}
