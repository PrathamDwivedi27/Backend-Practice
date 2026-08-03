public class Event {
    private final String eventId;
    private final String payload;

    public Event(String eventId, String payload){
        this.eventId = eventId;
        this.payload = payload;
    }

    public String getid(){
        return eventId;
    }

    public String getPayload(){
        return payload;
    }
}