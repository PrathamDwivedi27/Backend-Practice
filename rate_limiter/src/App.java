
import model.UserType;
import service.RateLimiterService;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Rate Limiter");

        RateLimiterService rateLimiter = new RateLimiterService();

        String userId= "pratham123";

        System.out.println("--- Testing FREE Tier ---");
        System.out.println("Capacity: 10, Refill: 10 per minute");

        for (int i = 1; i <= 12; i++) {
            boolean allowed = rateLimiter.isAllowed(userId, UserType.FREE);
            if (allowed) {
                System.out.println("Request " + i + ": ALLOWED");
            } else {
                System.out.println("Request " + i + ": THROTTLED (Bucket empty)");
            }
        }

        // 2. Simulate waiting for tokens to refill
        System.out.println("\nWaiting for 7 seconds to let tokens refill...");
        Thread.sleep(7000); // 7 seconds * 0.166 tokens/sec = ~1.16 tokens refilled

        // 3. Try again
        System.out.println("\n--- Testing after wait ---");
        boolean allowedAfterWait = rateLimiter.isAllowed(userId, UserType.FREE);
        System.out.println("Request 13: " + (allowedAfterWait ? "ALLOWED" : "THROTTLED"));
    }
}
