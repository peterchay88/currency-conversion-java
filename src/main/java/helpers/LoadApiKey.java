package main.java.helpers;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class LoadApiKey {

    String apiKey;

    public LoadApiKey(){
        this.apiKey = getApiKey();
    }

    private String getApiKey() {
        String fromEnv = System.getenv("API_KEY");
        if (fromEnv != null && !fromEnv.isEmpty()) {
            return fromEnv;
        }
        return loadFromEnvFile("secrets.env", "API_KEY");
    }

    private String loadFromEnvFile(String path, String key) {
        try (BufferedReader r = Files.newBufferedReader(Paths.get(path))) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                int idx = line.indexOf('=');
                if (idx <= 0) continue;
                String k = line.substring(0, idx).trim();
                String v = line.substring(idx + 1).trim();
                if (k.equals(key)) return v;
            }
        } catch (IOException ignored) {
        }
        return null;
    }

    public String getApiKeyPublic() {
        return apiKey;
    }
}
