import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import org.json.JSONObject;

public class WeatherApp {

    public static void main(String[] args) {
        try {
            // Public Weather API (No API key required)
            String apiUrl =
                "https://api.open-meteo.com/v1/forecast?latitude=28.61&longitude=77.23&current_weather=true";

            // Create URL object
            URL url = new URL(apiUrl);

            // Open HTTP connection
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            // Read response
            BufferedReader reader =
                new BufferedReader(new InputStreamReader(conn.getInputStream()));

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // Parse JSON response
            JSONObject jsonObject = new JSONObject(response.toString());
            JSONObject weather = jsonObject.getJSONObject("current_weather");

            // Extract data
            double temperature = weather.getDouble("temperature");
            double windSpeed = weather.getDouble("windspeed");

            // Display structured output
            System.out.println("----- Weather Report -----");
            System.out.println("Temperature : " + temperature + " °C");
            System.out.println("Wind Speed  : " + windSpeed + " km/h");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
