package model;

public class TokenBucket {
    private final long maxCapacity; // max capacity of the bucket
    private final double refillRatePerSecond;   // we have to constantly fill the bucket also

    private double currentTokens;       // double to handle fractional math
    private long lastRefillTimestamp;       // this will come handy in lazy loading, last time when we checked bucket

    public TokenBucket(long maxCapacity, double refillRatePerSecond){
        this.maxCapacity=maxCapacity;
        this.refillRatePerSecond=refillRatePerSecond;
        this.currentTokens = maxCapacity;       // bucket starts full
        this.lastRefillTimestamp=System.currentTimeMillis();

    }

    // lazy refilling
    /*Instead of a background timer constantly adding tokens (which kills server performance), 
    we only calculate owed tokens at the exact moment the user asks for permission. */
    private void refill(){
        long now= System.currentTimeMillis();
        
        // Step A: How long has it been since we last checked?
        double timeElapsedInSeconds= (now - this.lastRefillTimestamp) /1000.0;

        // Step B: How many tokens did they earn in that time?
        double tokensToAdd= timeElapsedInSeconds*this.refillRatePerSecond;

        // Step C: Add the tokens, but don't overflow the bucket
        if(tokensToAdd > 0){
            this.currentTokens=Math.min(this.maxCapacity, this.currentTokens+tokensToAdd);
            this.lastRefillTimestamp=now;
        }
    }

    public synchronized boolean allowRequest(){
        // refill accumulated tokens

        refill();

        // check for at least full token
        if(this.currentTokens>=1.0){
            this.currentTokens-=1.0;
            return true;        // allow request
        }

        return false;   // bucket empty , Request throttled
    }
}
