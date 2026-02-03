package handler;

import model.Event;

import java.util.ArrayList;
import java.util.List;

public class EventBus {
    private final List<EventHandler> eventHandlers = new ArrayList<>();

    public void publish(Event event) {
        for(EventHandler eventHandler : eventHandlers){
                eventHandler.handle(event);
            }
        }
}

