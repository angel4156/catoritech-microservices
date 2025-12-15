package catoritech.services.login.kafka;

import io.smallrye.reactive.messaging.annotations.Blocking;
import io.smallrye.reactive.messaging.kafka.KafkaRecord;
import io.smallrye.mutiny.Uni;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.jboss.logging.Logger;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class BonusEventHandler {

    private static final Logger LOGGER = Logger.getLogger(BonusEventHandler.class);

    @Incoming("player-bonus-updates") // Assumes the Kafka topic is bound to this channel
    @Blocking // Optional: If the logic involves blocking operations
    public Uni<Void> onBonusUpdate(KafkaRecord<String, String> record) {
        // Log the record
        LOGGER.infof("Received Bonus Update: %s", record.getPayload());

        // Process the record asynchronously
        return Uni.createFrom().voidItem(); // Returning Uni<Void> to indicate completion
    }
}
