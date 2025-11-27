package zeev.fraiman.differentapi;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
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
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WeatherReport extends AppCompatActivity {

    private static final String API_KEY = "71a53e4dd2fe82bdb5efa5d7300fc9f4";

    private TextView locationName, forecastDate, avgTemp, maxTemp, minTemp, weatherDesc;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather_report);

        locationName = findViewById(R.id.location_name);
        forecastDate = findViewById(R.id.forecast_date);
        avgTemp = findViewById(R.id.avg_temp);
        maxTemp = findViewById(R.id.max_temp);
        minTemp = findViewById(R.id.min_temp);
        weatherDesc = findViewById(R.id.weather_desc);
        progressBar = findViewById(R.id.progress_bar);

        Intent intent = getIntent();
        String queryType = intent.getStringExtra("QUERY_TYPE");
        String queryData = intent.getStringExtra("QUERY_DATA");

        if (queryType != null && queryData != null && !queryData.isEmpty()) {
            fetchWeather(queryType, queryData);
        }
    }

    private void fetchWeather(String queryType, String queryData) {
        progressBar.setVisibility(View.VISIBLE);
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            HttpURLConnection conn = null;
            try {
                String apiUrl;
                if ("By GPS".equals(queryType)) {
                    String[] coords = queryData.split(",");
                    String lat = coords[0];
                    String lon = coords[1];
                    apiUrl = "https://api.openweathermap.org/data/2.5/forecast?lat=" + lat + "&lon=" + lon + "&appid=" + API_KEY + "&units=metric";
                } else {
                    // For "By Location Name", "By Landmark", "By Airport"
                    String encodedLocation = URLEncoder.encode(queryData, "UTF-8");
                    apiUrl = "https://api.openweathermap.org/data/2.5/forecast?q=" + encodedLocation + "&appid=" + API_KEY + "&units=metric";
                }

                URL url = new URL(apiUrl);
                conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(10000);
                conn.setReadTimeout(10000);

                int responseCode = conn.getResponseCode();
                InputStream inputStream = (responseCode == HttpURLConnection.HTTP_OK) ? conn.getInputStream() : conn.getErrorStream();
                BufferedReader in = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder content = new StringBuilder();
                String inputLine;
                while ((inputLine = in.readLine()) != null) {
                    content.append(inputLine);
                }
                in.close();
                String response = content.toString();

                if (responseCode != HttpURLConnection.HTTP_OK) {
                    JSONObject errorJson = new JSONObject(response);
                    throw new Exception(errorJson.getString("message"));
                }

                JSONObject responseJson = new JSONObject(response);
                JSONArray forecastList = responseJson.getJSONArray("list");

                Calendar calendar = Calendar.getInstance();
                calendar.add(Calendar.DAY_OF_YEAR, 1);
                Date tomorrow = calendar.getTime();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                String tomorrowDateString = sdf.format(tomorrow);

                JSONObject tomorrowWeather = null;
                for (int i = 0; i < forecastList.length(); i++) {
                    JSONObject forecast = forecastList.getJSONObject(i);
                    if (forecast.getString("dt_txt").contains(tomorrowDateString + " 12:00:00")) {
                        tomorrowWeather = forecast;
                        break;
                    }
                }
                
                // Get the location name from the API response
                String finalLocationName = responseJson.getJSONObject("city").getString("name");

                if (tomorrowWeather != null) {
                    JSONObject main = tomorrowWeather.getJSONObject("main");
                    double temp = main.getDouble("temp");
                    double tempMin = main.getDouble("temp_min");
                    double tempMax = main.getDouble("temp_max");
                    String description = tomorrowWeather.getJSONArray("weather").getJSONObject(0).getString("description");

                    handler.post(() -> {
                        progressBar.setVisibility(View.GONE);
                        locationName.setText(finalLocationName);
                        forecastDate.setText("Forecast for: " + tomorrowDateString);
                        avgTemp.setText("Temperature: " + String.format(Locale.US, "%.1f", temp) + "°C");
                        maxTemp.setText("Max Temp: " + String.format(Locale.US, "%.1f", tempMax) + "°C");
                        minTemp.setText("Min Temp: " + String.format(Locale.US, "%.1f", tempMin) + "°C");
                        weatherDesc.setText("Description: " + description);
                    });
                } else {
                     throw new Exception("Tomorrow's forecast not found.");
                }

            } catch (Exception e) {
                e.printStackTrace();
                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    locationName.setText("Error: " + e.getMessage());
                });
            } finally {
                 if(conn != null) {
                    conn.disconnect();
                 }
            }
        });
    }
}