
import java.util.HashMap;
import java.util.Map;
import models.UserProfile;

public class UserProfileLRUCache {
    private class Node {
        Node prev;
        Node next;

        String key;
        UserProfile userProfile;

        public Node(String key, UserProfile userProfile){
            this.key=key;       // userId   We store key in node so that when we remove in case of capacity full , we can delete from map also because we need key.
            this.userProfile = userProfile;
        }
    }

    private final int capacity;
    private final Map<String, Node> cacheMap; 
    private final Node head;
    private final Node tail;

    public UserProfileLRUCache(int capacity){
        this.capacity = capacity;
        this.cacheMap = new HashMap<>();

        // Dummy head and tail prevent NullPointerExceptions during pointer wiring
        this.head = new Node("HEAD", null);
        this.tail = new Node("TAIL", null);

        head.next = tail;
        tail.prev =head;
    }

    // core operations
    public UserProfile get(String userId){
        Node node = cacheMap.get(userId);
        if(node==null){
            // cache miss
            return null;
        }

        // cache.hit
        moveToFront(node);
        return node.userProfile;
    }

    public void put(String userId, UserProfile userProfile){
        Node existingNode = cacheMap.get(userId);

        if(existingNode !=null){
            existingNode.userProfile = userProfile;
            moveToFront(existingNode);
        }
        else {
            Node newNode = new Node (userId, userProfile);
            cacheMap.put(userId, newNode);

            addToFront(newNode);

            if(cacheMap.size() > capacity){
                Node lruNode = popTail();
                cacheMap.remove(lruNode.key);
            }
        }
    }

    private void addToFront(Node node){
        node.prev=head;
        node.next=head.next;

        head.next.prev = node;
        head.next = node;
    }

    private void removeNode(Node node){
        Node prevNode= node.prev;
        Node nextNode= node.next;

        prevNode.next=nextNode;
        nextNode.prev=prevNode;
    }

    private void moveToFront(Node node){
        removeNode(node);
        addToFront(node);
    }

    private Node popTail(){
        Node lruNode= tail.prev;
        removeNode(lruNode);
        return lruNode;
    }

    
}
