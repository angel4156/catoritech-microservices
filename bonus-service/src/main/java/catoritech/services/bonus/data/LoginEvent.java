package catoritech.services.bonus.data;

public class LoginEvent {
    private String playerId;
    private String username;
    private long timestamp;

    // Constructors, getters, and setters

    public LoginEvent() {
    }

    public LoginEvent(String playerId, String username, long timestamp) {
        this.playerId = playerId;
        this.username = username;
        this.timestamp = timestamp;
    }

    public String getPlayerId() {
        return playerId;
    }

    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
