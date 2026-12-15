package smartcampus.model;

public class User {
    private final String userId;
    private final String name;
    private final UserCategory category;

    public User(String userId, String name, UserCategory category) {
        this.userId = userId;
        this.name = name;
        this.category = category;
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public UserCategory getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return name + " (" + userId + " - " + category + ")";
    }
}