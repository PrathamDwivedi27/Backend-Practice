
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        // 1. Choose our strategy
        ShorteningStrategy randomStrategy = new RandomAlphaNumericStrategy();

        // 2. Pass it to the Manager
        UrlShortenerManager shortener = new UrlShortenerManager(randomStrategy);
        String baseUrl = "http://tiny.cc/";

        // 3. Let's test it out with a project repository!
        String myProjectUrl = "https://github.com/pratham/altverse-backend-api-v1";
        
        System.out.println("--- Shortening Process ---");
        String shortCode = shortener.shortenUrl(myProjectUrl);
        System.out.println("Original: " + myProjectUrl);
        System.out.println("Shortened: " + baseUrl + shortCode);

        // 4. Let's test the retrieval
        System.out.println("\n--- Retrieval Process ---");
        Optional<String> retrievedUrl = shortener.getOriginalUrl(shortCode);
        
        if (retrievedUrl.isPresent()) {
            System.out.println("Redirecting to: " + retrievedUrl.get());
        } else {
            System.out.println("Error: URL not found!");
        }

        // 5. Test duplicates (it should return the same code, not generate a new one)
        String duplicateCode = shortener.shortenUrl(myProjectUrl);
        System.out.println("\nDid it prevent a duplicate code? " + shortCode.equals(duplicateCode));
    }
}