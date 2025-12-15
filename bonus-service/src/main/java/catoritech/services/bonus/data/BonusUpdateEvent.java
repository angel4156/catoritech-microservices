package catoritech.services.bonus.data;

import java.math.BigDecimal;

public class BonusUpdateEvent {
    private String playerId;
    private BigDecimal bonusAmount;

    // Constructors, getters, and setters

    public BonusUpdateEvent() {
    }

    public BonusUpdateEvent(String playerId, BigDecimal bonusAmount) {
        this.playerId = playerId;
        this.bonusAmount = bonusAmount;
    }

    public String getPlayerId() {
        return playerId;
    }

    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }

    public BigDecimal getBonusAmount() {
        return bonusAmount;
    }

    public void setBonusAmount(BigDecimal bonusAmount) {
        this.bonusAmount = bonusAmount;
    }
}
