
import models.UserProfile;
import models.UserType;

public class Main {
    public static void main(String[] args) {
        // Initialize a cache that can only hold 2 profiles
        UserProfileLRUCache cache = new UserProfileLRUCache(2);

        System.out.println("Adding Alice (FREE) and Bob (PREMIUM)...");
        cache.put("u_1", new UserProfile("u_1", "Alice", UserType.FREE));
        cache.put("u_2", new UserProfile("u_2", "Bob", UserType.PREMIUM));

        System.out.println("Fetching Alice: " + cache.get("u_1")); // Alice is now most recently used

        System.out.println("\nAdding Charlie (ADMIN). This should evict the LRU...");
        cache.put("u_3", new UserProfile("u_3", "Charlie", UserType.ADMIN));

        System.out.println("Fetching Bob (Expected null, he was evicted): " + cache.get("u_2"));
        System.out.println("Fetching Alice (Should still be here): " + cache.get("u_1"));
        System.out.println("Fetching Charlie (Should be here): " + cache.get("u_3"));
    }
}