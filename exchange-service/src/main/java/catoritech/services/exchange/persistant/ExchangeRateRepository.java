package catoritech.services.exchange.persistant;

import catoritech.services.exchange.data.ExchangeRate;
import jakarta.transaction.Transactional;
import jakarta.enterprise.context.ApplicationScoped;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;

public interface ExchangeRateRepository extends PanacheRepositoryBase<ExchangeRate, Long> {
    void clearRates();}