package utils;

public class User {
    private String id;
    private String tc;
    private String password;
    private String expected;
    private String description;

    // Constructor
    public User() {
    }

    public User(String id, String tc, String password, String expected, String description) {
        this.id = id;
        this.tc = tc;
        this.password = password;
        this.expected = expected;
        this.description = description;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getTc() {
        return tc;
    }

    public String getPassword() {
        return password;
    }

    public String getExpected() {
        return expected;
    }

    public String getDescription() {
        return description;
    }

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setTc(String tc) {
        this.tc = tc;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setExpected(String expected) {
        this.expected = expected;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", tc='" + tc + '\'' +
                ", password='" + password + '\'' +
                ", expected='" + expected + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}