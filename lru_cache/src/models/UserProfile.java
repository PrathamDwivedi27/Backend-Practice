package models;

public class UserProfile {
    private final String userId;
    private final String name;
    private UserType tier;

    public UserProfile(String userId, String name, UserType tier){
        this.userId = userId;
        this.name = name;
        this.tier= tier;
    }

    // getters
    public String getName(){
        return name;
    }
    public String getId (){
        return userId;
    }

}
