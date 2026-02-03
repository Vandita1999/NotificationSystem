package model;

import java.util.Map;

public class EventRequest {
    private String type;
    private Map<String,Object> payload;

    public EventRequest(String type, Map<String,Object> payload) {
        this.type = type;
        this.payload = payload;
    }
}
