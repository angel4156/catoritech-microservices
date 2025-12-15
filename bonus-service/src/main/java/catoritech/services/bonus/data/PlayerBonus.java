package catoritech.services.bonus.data;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.math.BigDecimal;

@Entity
public class PlayerBonus extends PanacheEntityBase {

    @Id
    public String playerId;

    public BigDecimal totalBonus;

    public static PlayerBonus findByPlayerId(String playerId) {
        return find("playerId", playerId).firstResult();
    }
}
