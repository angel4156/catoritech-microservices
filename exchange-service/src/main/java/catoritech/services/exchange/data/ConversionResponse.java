package catoritech.services.exchange.data;

public class ConversionResponse {
    private double originalAmount;
    private String originalCurrency;
    private double convertedAmount;
    private String targetCurrency;
    private double exchangeRate;

    public ConversionResponse(double originalAmount, String originalCurrency,
                              double convertedAmount, String targetCurrency, double exchangeRate) {
        this.originalAmount = originalAmount;
        this.originalCurrency = originalCurrency;
        this.convertedAmount = convertedAmount;
        this.targetCurrency = targetCurrency;
        this.exchangeRate = exchangeRate;
    }

    // Getters and setters
}