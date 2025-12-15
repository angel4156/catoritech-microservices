package catoritech.services.bonus.service;

import catoritech.services.bonus.data.PlayerBonus;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;

@ApplicationScoped
public class BonusService {

    @Transactional
    public PlayerBonus calculateAndSaveBonus(String playerId) {
        PlayerBonus playerBonus = PlayerBonus.findByPlayerId(playerId);

        if (playerBonus == null) {
            playerBonus = new PlayerBonus();
            playerBonus.playerId = playerId;
            playerBonus.totalBonus = BigDecimal.ZERO;
        }

        // Calculate bonus based on some logic (e.g., a flat bonus of 100)
        BigDecimal newBonus = playerBonus.totalBonus.add(new BigDecimal("100"));
        playerBonus.totalBonus = newBonus;

        return playerBonus;
    }
}
