package main.java.conversionRates;

import main.java.helpers.RoundNumber;

/**
 * Utility class that provides methods to convert amounts from euros to US dollars.
 * <p>
 * This class is non-instantiable (private constructor) and currently exposes a
 * private static method to perform the conversion using a fixed conversion rate
 * and delegating rounding to the {@code RoundNumber} utility.
 *
 * @since 1.0
 */
public class EuroConversion {

    private EuroConversion() {

    }

    /**
     * Convert an amount in euros to the specified target currency.
     * <p>
     * The method applies a fixed conversion rate based on the target currency and then rounds the result using
     * {@link RoundNumber#round(double)}.
     *
     * @param euro the amount in euros to convert; expected to be non-negative but
     *             negative values are passed through the same conversion logic
     *             (no explicit validation is performed)
     * @return the converted amount in US dollars rounded by {@code RoundNumber.round}
     * @see RoundNumber#round(double)
     */
    public static double convertEuro(double euro, String targetCurrency){
        double convertedAmount = euro / ConversionRates.valueOf(targetCurrency).getRate();
        return RoundNumber.round(convertedAmount);
    }
}