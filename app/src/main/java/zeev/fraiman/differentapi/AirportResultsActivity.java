package zeev.fraiman.differentapi;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AirportResultsActivity extends AppCompatActivity {

    private static final String API_KEY = "175a423d9dmsh83f89447f220530p102999jsnb1a470b72bdd";

    private TextView fromAirportsResults, toAirportsResults;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_airport_results);

        fromAirportsResults = findViewById(R.id.from_airports_results);
        toAirportsResults = findViewById(R.id.to_airports_results);
        progressBar = findViewById(R.id.airports_progress_bar);

        String fromCity = getIntent().getStringExtra("FROM_CITY");
        String toCity = getIntent().getStringExtra("TO_CITY");

        if (fromCity != null && toCity != null) {
            fetchAllAirportsSequentially(fromCity, toCity);
        }
    }

    private void fetchAllAirportsSequentially(String fromCity, String toCity) {
        progressBar.setVisibility(View.VISIBLE);
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            final String fromResult = fetchAirportsForCity(fromCity);
            
            try {
                // Wait for 1.1 seconds to avoid hitting the rate limit (1 request per second)
                Thread.sleep(1100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            final String toResult = fetchAirportsForCity(toCity);

            handler.post(() -> {
                progressBar.setVisibility(View.GONE);
                fromAirportsResults.setText(fromResult);
                toAirportsResults.setText(toResult);
            });
        });
    }

    private String fetchAirportsForCity(String city) {
        HttpURLConnection conn = null;
        try {
            String encodedCity = URLEncoder.encode(city, "UTF-8");
            URL url = new URL("https://aerodatabox.p.rapidapi.com/airports/search/term?q=" + encodedCity);

            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("X-RapidAPI-Key", API_KEY);
            conn.setRequestProperty("X-RapidAPI-Host", "aerodatabox.p.rapidapi.com");

            int responseCode = conn.getResponseCode();
            InputStream inputStream = (responseCode == HttpURLConnection.HTTP_OK) ? conn.getInputStream() : conn.getErrorStream();
            
            StringBuilder response = new StringBuilder();
            try (BufferedReader in = new BufferedReader(new InputStreamReader(inputStream))) {
                String line;
                while ((line = in.readLine()) != null) {
                    response.append(line);
                }
            }

            if (responseCode != HttpURLConnection.HTTP_OK) {
                JSONObject errorJson = new JSONObject(response.toString());
                return "Error for " + city + ": " + errorJson.getString("message");
            }

            JSONObject json = new JSONObject(response.toString());
            JSONArray items = json.getJSONArray("items");

            if (items.length() == 0) {
                return "No airports found for " + city;
            }

            StringBuilder resultBuilder = new StringBuilder("Airports in " + city + ":\n");
            for (int i = 0; i < items.length(); i++) {
                JSONObject airport = items.getJSONObject(i);
                String name = airport.getString("name");
                String iata = airport.getString("iata");
                resultBuilder.append(String.format("- %s (%s)\n", name, iata));
            }
            return resultBuilder.toString();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error searching for airports in " + city + ": " + e.getMessage();
        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
    }
}
