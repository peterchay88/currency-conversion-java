package main.java;

import main.java.rates.ExchangeRateFinder;


public class CurrencyConverter {


    public static void main (String[] args) throws Exception {

        ExchangeRateFinder exchangeRateFinder = new ExchangeRateFinder();
        String response = exchangeRateFinder.getExchangeRates("USD");

        System.out.println(response);
    }
}
