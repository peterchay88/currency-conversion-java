package main.java.conversionRates;

import main.java.helpers.RoundNumber;

/**
 * Utility class for converting amounts from US Dollars (USD) to other currencies.
 *
 * <p>This class provides static helper methods for currency conversion. It is not
 * instantiable (private constructor) because it only contains static methods.</p>
 *
 * <p>Conversion rates in this class are hard-coded for demonstration purposes
 * and should not be used for production financial calculations. For real-world
 * applications, obtain rates from a reliable external service and consider
 * using BigDecimal for precise monetary arithmetic.</p>
 */
public class USDConversion {

    private USDConversion(){

    }

    /**
     * Converts an amount in US Dollars (USD) to the specified target currency.
     *
     * <p>This method uses a fixed conversion rate based on the target currency and
     * delegates rounding to {@link RoundNumber#round(double)} so the returned
     * value is rounded to two decimal places.</p>
     *
     * @param usd the amount in US Dollars to convert
     * @return the equivalent amount in Euros, rounded to two decimal places
     */
    public static double convertUsd(double usd, String targetCurrency){
        double convertedAmount = usd * ConversionRates.valueOf(targetCurrency).getRate();
        System.out.println("USD to " + targetCurrency + ": " + RoundNumber.round(convertedAmount));
        
        return RoundNumber.round(convertedAmount);
    }
}
