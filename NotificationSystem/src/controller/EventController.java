package controller;

import handler.EventBus;
import model.EventRequest;
import model.Event;
import model.EventType;
import model.Notification;
import repository.InMemoryEventStore;
import repository.InMemoryNotificationStore;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static model.NotificationStatus.FAILED;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventBus eventBus;
    private final InMemoryEventStore eventRepo;
    private final InMemoryNotificationStore notificationRepo;

    public EventController(EventBus eventBus, InMemoryEventStore eventRepo, InMemoryNotificationStore notificationRepo) {
        this.eventBus = eventBus;
        this.eventRepo = eventRepo;
        this.notificationRepo = notificationRepo;
    }

    @PostMapping
    public ResponseEntity<T> createEvent(@RequestBody EventRequest request) {
        EventType eventType = EventType.valueOf(request.getType());
        Event event =  new Event();

        event.setType(eventType);
        event.setPayload(request.getPayload);
        eventRepo.save(event);

        eventBus.publish(event);
        return ResponseEntity.accepted().body(Map.of("eventId",event.getId));

    }

    @GetMapping("/{id}/notifications")
    public ResponseEntity<Event> getEvent(@PathVariable String id) {
        return notificationRepo.findByEventId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound());
    }

    @GetMapping("/failed-notifications")
    public ResponseEntity<List<Notification>> getFailedNotification() {
        List<Notification> failed =  notificationRepo.findAll().stream()
                .filter(n->n.getStatus()==FAILED).collect(Collectors.toList());

        return ResponseEntity.ok(failed);
    }




}
