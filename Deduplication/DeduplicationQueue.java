
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;



public class DeduplicationQueue {
    private final Queue<Event> queue;
    private final Set<String> seenEventIds;

    public DeduplicationQueue(){
        this.queue = new LinkedList<>();
        this.seenEventIds = new HashSet<>();
    }

    public boolean enqueue(Event event){
        if(seenEventIds.contains(event.getid())){
            System.out.println("Duplicate found");
            return false;
        }

        seenEventIds.add(event.getid());
        queue.offer(event);
        return true;
    }

    public Event processNext(){
        Event nextEvent=queue.poll();
        if(nextEvent!=null){
            System.out.println("Event is processing" + nextEvent.getid());
        }
        return nextEvent;
    }
}