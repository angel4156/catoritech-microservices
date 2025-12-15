package catoritech.services.bonus.kafka;

import catoritech.services.bonus.data.BonusUpdateEvent;
import catoritech.services.bonus.data.LoginEvent;
import catoritech.services.bonus.data.PlayerBonus;
import catoritech.services.bonus.service.BonusService;
import io.smallrye.mutiny.Uni;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.eclipse.microprofile.reactive.messaging.Outgoing;
import org.eclipse.microprofile.reactive.messaging.Message;
import io.smallrye.reactive.messaging.annotations.Blocking;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import io.smallrye.reactive.messaging.kafka.KafkaRecord;
import io.smallrye.reactive.messaging.kafka.api.OutgoingKafkaRecordMetadata;

import java.math.BigDecimal;

@ApplicationScoped
public class BonusEventListener {

    @Inject
    BonusService bonusService;

    @Incoming("player-login-events")
    @Blocking
    public Uni<Void> onPlayerLogin(KafkaRecord<Long, LoginEvent> loginEvent) {
        String playerId = loginEvent.getPayload().getPlayerId();

        // Calculate the bonus for the player
        PlayerBonus playerBonus = bonusService.calculateAndSaveBonus(playerId);

        // Send bonus update event back to Kafka
        sendBonusUpdate(playerId, playerBonus.totalBonus);
        return Uni.createFrom().voidItem();
    }

    @Outgoing("player-bonus-updates")
    public Message<BonusUpdateEvent> sendBonusUpdate(String playerId, BigDecimal bonusAmount) {
        BonusUpdateEvent newEvent = new BonusUpdateEvent();
        newEvent.setPlayerId(playerId);
        newEvent.setBonusAmount(bonusAmount);

        // Add metadata (e.g., headers) for the Kafka event
        return Message.of(newEvent)
                .addMetadata(OutgoingKafkaRecordMetadata.<String>builder()
                        .withKey(String.valueOf(playerId))
                        .build());
    }
}
