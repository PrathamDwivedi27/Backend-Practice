import java.util.HashMap;
import java.util.Map;
import models.UserProfile;

class UserProfileLRUCacheTTL {
    
    // 1. Add a global TTL configuration
    private final int capacity;
    private final long ttlMilliseconds; 
    private final Map<String, Node> cacheMap;
    private final Node head;
    private final Node tail;

    // 2. Add an expiration timestamp to the Node
    private class Node {
        String key;
        UserProfile profile;
        long expiryTime; // Tracks exactly when this node dies
        Node prev;
        Node next;

        public Node(String key, UserProfile profile, long ttlMilliseconds) {
            this.key = key;
            this.profile = profile;
            // Set the exact millisecond this node will expire
            this.expiryTime = System.currentTimeMillis() + ttlMilliseconds; 
        }
    }

    public UserProfileLRUCacheTTL(int capacity, long ttlMilliseconds) {
        this.capacity = capacity;
        this.ttlMilliseconds = ttlMilliseconds;
        this.cacheMap = new HashMap<>();
        
        this.head = new Node("HEAD", null, 0);
        this.tail = new Node("TAIL", null, 0);
        head.next = tail;
        tail.prev = head;
    }

    // 3. Lazy Eviction inside the get() method
    public UserProfile get(String userId) {
        Node node = cacheMap.get(userId);
        
        if (node == null) {
            return null; // Cache miss
        }
        
        // --- TTL CHECK: Is this data stale? ---
        if (System.currentTimeMillis() > node.expiryTime) {
            removeNode(node);          // 1. Snip from Linked List
            cacheMap.remove(userId);   // 2. Erase from Map
            return null;               // 3. Treat as a cache miss
        }
        
        // Data is still fresh. Move to front and return.
        moveToFront(node);
        return node.profile;
    }

    public void put(String userId, UserProfile profile) {
        Node existingNode = cacheMap.get(userId);

        if (existingNode != null) {
            existingNode.profile = profile;
            // Reset the expiration clock because it was just updated
            existingNode.expiryTime = System.currentTimeMillis() + ttlMilliseconds;
            moveToFront(existingNode);
        } else {
            // Pass the TTL into the new node
            Node newNode = new Node(userId, profile, ttlMilliseconds);
            cacheMap.put(userId, newNode);
            addToFront(newNode);

            if (cacheMap.size() > capacity) {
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