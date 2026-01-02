package main.java.conversionRates;

/**
 * Enum representing conversion rates for various currencies.
 *
 * <p>This enum currently includes the conversion rate from US Dollars (USD)
 * to the other countries currency. Additional currencies and their rates 
 * can be added as needed.</p>
 *
 * <p>Conversion rates are hard-coded for demonstration purposes and should not
 * be used for production financial calculations. For real-world applications,
 * obtain rates from a reliable external service.</p>
 */
public enum ConversionRates {
    EURO(0.85),
    JAPANESE_YEN(156.93); 

    private final double rate;

    /**
     * Constructor for ConversionRates enum.
     *
     * @param rate the conversion rate associated with the currency
     */
    ConversionRates(double rate) {
        this.rate = rate;
    }

    /**
     * Gets the conversion rate for the currency.
     *
     * @return the conversion rate
     */
    public double getRate() {
        return rate;
    }
}