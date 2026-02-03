package repository;

import model.Event;
import model.EventType;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class InMemoryEventStore {

    private ConcurrentMap<String, Event> eventById = new ConcurrentHashMap<>();
    private ConcurrentMap<EventType, List<Event>> eventByType = new ConcurrentHashMap<>();

    public void save(Event event) {
        eventById.put(event.getId(),event);
        eventByType.put(event.getEventType(),event);
    }


    public Event findById(String id) {
        return eventById.get(id);
    }

}
