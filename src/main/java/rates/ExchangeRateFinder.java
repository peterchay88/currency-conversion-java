package main.java.rates;

import main.java.helpers.LoadApiKey;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;


/**
 * ExchangeRateFinder retrieves currency exchange rates from the exchangerate-api.com
 * service (v6 API). It builds and reuses a single HttpClient and uses the
 * {@link main.java.helpers.LoadApiKey} helper to obtain the API key.
 *
 * <p>Usage example:
 * <pre>
 * ExchangeRateFinder finder = new ExchangeRateFinder();
 * String json = finder.getExchangeRates();
 * </pre>
 * The returned {@code String} is the raw JSON response from the API.
 *</p>
 *
 * <p>Important notes:
 * <ul>
 *   <li>The {@link #getExchangeRates()} method performs a synchronous network call and may block.</li>
 *   <li>Callers should handle {@link Exception} (e.g. IOException, InterruptedException) thrown by that method.</li>
 * </ul>
 * </p>
 */
public class ExchangeRateFinder {

    String baseUrl = "https://v6.exchangerate-api.com/v6/";
    LoadApiKey loadApiKey = new LoadApiKey();
    String apiKey;

    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    /**
     * Constructs a new ExchangeRateFinder and loads the API key using
     * {@link main.java.helpers.LoadApiKey#getApiKeyPublic()}.
     */
    public ExchangeRateFinder(){
        this.apiKey = loadApiKey.getApiKeyPublic();
    }

    /**
     * Performs a synchronous HTTP GET request to fetch the latest exchange rates
     * for USD from the configured API endpoint.
     *
     * @return the response body as a JSON string containing exchange rates keyed by currency code
     * @throws Exception if the HTTP request fails or the thread is interrupted
     */
    public String getExchangeRates(String currency) throws Exception{
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + apiKey + "/latest/" + currency))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();

        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }

}
