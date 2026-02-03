package handler;

import model.EventType;

import java.util.EnumMap;
import java.util.Set;

import static model.ChannelType.*;
import static model.EventType.ORDER_PLACED;

public class RuleEngine {

    private final EnumMap<EventType, NotificationRule> policy = new EnumMap<EventType, NotificationRule>(EventType.class);

    public NotificationRule policyFor(EventType eventType) {
        return policy.get(eventType);
    }

    public void updatePolicy(EventType eventType, NotificationRule notificationRule) {
        policy.put(eventType,notificationRule);
    }

    public void init() {
        policy.add(ORDER_PLACED, Set.of(EMAIL,PUSH));


    }
}
