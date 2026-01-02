package main.java.helpers;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class RoundNumber {

    private RoundNumber(){}

    /**
     * Rounds a double to the nearest second decimal point
     *
     * @param number Number to round
     * */
    public static double round(double number){
        BigDecimal bd = BigDecimal.valueOf(number).setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }
}
