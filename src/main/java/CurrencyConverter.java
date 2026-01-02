package main.java;

import main.java.conversionRates.USDConversion;

public class CurrencyConverter {


    public static void main (String[] args){
        USDConversion.convertUsd(1, "JAPANESE_YEN");
        USDConversion.convertUsd(1, "EURO");
    }
}
