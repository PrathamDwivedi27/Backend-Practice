public class UrlMapping {
    private String longUrl;
    private String shortUrl;
    private long createdAt;

    public UrlMapping(String longUrl, String shortUrl){
        this.longUrl = longUrl;
        this.shortUrl = shortUrl;
        this.createdAt = System.currentTimeMillis();
    }

    public String getLongUrl(){ return longUrl;}
    public String getShortUrl(){ return shortUrl;}

}
