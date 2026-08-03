package service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import model.TokenBucket;
import model.UserType;

public class RateLimiterService {
    private final Map<String, TokenBucket> clientBuckets;

    // ConcurrentHashMap prevents crashes when 1000 users hit the service at once
    public RateLimiterService(){
        this.clientBuckets=new ConcurrentHashMap<>();
    }

    public boolean isAllowed(String clientId, UserType userType){
        // computeIfAbsent is an atomic operation. 
        // It guarantees that if two requests from the same new user arrive 
        // at the exact same millisecond, only ONE bucket is created.

        TokenBucket bucket = clientBuckets.computeIfAbsent(clientId, id-> createBucketForUser(userType));

        return bucket.allowRequest();
    }

    private TokenBucket createBucketForUser(UserType userType){
        switch (userType){
            case PREMIUM:
                return new TokenBucket(100, 100.0/60.0);
            case FREE:
                return new TokenBucket(10, 10/60.0);
            default:
                return new TokenBucket(10, 10.0 / 60.0);
        }
    }
}
