package catoritech.services.login.service;

import catoritech.services.login.data.LoginRequest;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Channel;
import io.vertx.core.json.JsonObject;

@ApplicationScoped
public class LoginService {

    // Inject the Emitter for sending Kafka messages to the "player-login-events" topic
    @Inject
    @Channel("player-login-events")
    Emitter<String> emitter;

    // Simulate user authentication
    public boolean authenticateUser(LoginRequest request) {
        // In a real-world scenario, you'd check the username and password from a database.
        return "password123".equals(request.password);  // Placeholder check
    }

    // Trigger a Kafka login event
    public void triggerLoginEvent(Long playerId) {
        JsonObject loginEvent = new JsonObject()
                .put("playerId", playerId)
                .put("event", "LOGIN")
                .put("timestamp", System.currentTimeMillis());

        // Send the event to Kafka using the Emitter
        emitter.send(loginEvent.encode())
                .whenComplete((success, failure) -> {
                    if (failure != null) {
                        System.out.println("Failed to send login event: " + failure.getMessage());
                    } else {
                        System.out.println("Login event successfully sent for playerId: " + playerId);
                    }
                });
    }
}
