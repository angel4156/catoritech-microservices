package catoritech.services.exchange.persistant;

import catoritech.services.exchange.data.ExchangeRate;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ExchangeRateRepositoryImpl implements ExchangeRateRepository {

    @Override
    @Transactional
    public void clearRates() {
        getEntityManager().createQuery("DELETE FROM ExchangeRate").executeUpdate();
    }

}