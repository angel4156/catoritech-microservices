package catoritech.services.exchange.controller;

import catoritech.services.exchange.data.ConversionResponse;
import catoritech.services.exchange.data.ExchangeRate;
import catoritech.services.exchange.persistant.ExchangeRateRepository;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Response;
import jakarta.inject.Inject;

@Path("/convert")
public class ExchangeController {

    @Inject
    ExchangeRateRepository exchangeRateRepository;

    @GET
    public Response convert(@QueryParam("sourceCurrency") String sourceCurrency,
                            @QueryParam("targetCurrency") String targetCurrency,
                            @QueryParam("amount") double amount) {

        ExchangeRate sourceRate = exchangeRateRepository.find("currency", sourceCurrency).firstResult();
        ExchangeRate targetRate = exchangeRateRepository.find("currency", targetCurrency).firstResult();

        if (sourceRate == null || targetRate == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Invalid currency code").build();
        }

        double convertedAmount = amount / sourceRate.getRate() * targetRate.getRate();
        ConversionResponse result = new ConversionResponse(amount, sourceCurrency, convertedAmount, targetCurrency, targetRate.getRate());

        return Response.ok(result).build();
    }
}
