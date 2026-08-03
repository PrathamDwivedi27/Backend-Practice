
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UrlShortenerManager {
    private Map<String, UrlMapping> shortCodeToMapping;
    private Map<String, String> longUrlToShortCode; 

    private ShorteningStrategy strategy;

    public UrlShortenerManager(ShorteningStrategy strategy){
        this.shortCodeToMapping = new HashMap<>();
        this.longUrlToShortCode = new HashMap<>();
        this.strategy = strategy;
    }

    public String shortenUrl(String longUrl){
        if (longUrlToShortCode.containsKey(longUrl)) {
            return longUrlToShortCode.get(longUrl);
        }

        String shortCode = strategy.generateCode();

        // handle rare collisions (if the random generator picks an existing code)

        while(shortCodeToMapping.containsKey(shortCode)){
            shortCode = strategy.generateCode();
        }

        UrlMapping newMapping = new UrlMapping(longUrl, shortCode);
        shortCodeToMapping.put(shortCode, newMapping);
        longUrlToShortCode.put(longUrl, shortCode);

        return shortCode;
    }

    // We use Optional here just like you did in Ride-Hailing!
    public Optional<String> getOriginalUrl(String shortCode) {
        UrlMapping mapping = shortCodeToMapping.get(shortCode);
        if (mapping != null) {
            return Optional.of(mapping.getLongUrl());
        }
        return Optional.empty(); // Returns safely if the short code doesn't exist
    }
}
