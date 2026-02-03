package handler;

import model.Event;
import model.EventType;

public interface EventHandler {
    void handle(Event event);
    EventType eventType();
}

public class OrderPlacedHandler implement Eventhandler {

}

public class OrderPlacedHandler implement Eventhandler {

}