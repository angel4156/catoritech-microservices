package catoritech.services.exchange.background;

import catoritech.services.exchange.data.ExchangeRate;
import catoritech.services.exchange.persistant.ExchangeRateRepository;
import catoritech.services.exchange.service.ExchangeRateService;
import io.quarkus.scheduler.Scheduled;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.io.IOException;
import org.json.JSONObject;

public class ExchangeRateUpdater {

    @Inject
    ExchangeRateService exchangeRateService;

    @Inject
    ExchangeRateRepository exchangeRateRepository; // Assuming you have this repository

    @Scheduled(every = "24h")
    @Transactional
    public void updateExchangeRates() {
        try {
            JSONObject rates = exchangeRateService.fetchExchangeRates();
            JSONObject ratesJson = rates.getJSONObject("rates");

            // Clear existing rates in database
            exchangeRateRepository.clearRates();

            // Save new rates
            ratesJson.keys().forEachRemaining(currency -> {
                double rate = ratesJson.getDouble(currency);
                exchangeRateRepository.persist(new ExchangeRate(currency, rate));
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
