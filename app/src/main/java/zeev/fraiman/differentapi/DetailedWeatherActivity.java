package zeev.fraiman.differentapi;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DetailedWeatherActivity extends AppCompatActivity {

    private static final String API_KEY = "71a53e4dd2fe82bdb5efa5d7300fc9f4";

    private TextView locationName, windInfo, cloudInfo, sunInfo;
    private ImageView weatherIcon;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detailed_weather);

        locationName = findViewById(R.id.detailed_location_name);
        windInfo = findViewById(R.id.wind_info);
        cloudInfo = findViewById(R.id.cloud_info);
        sunInfo = findViewById(R.id.sun_info);
        weatherIcon = findViewById(R.id.weather_icon);
        progressBar = findViewById(R.id.detailed_progress_bar);

        Intent intent = getIntent();
        String city = intent.getStringExtra("QUERY_DATA");

        if (city != null && !city.isEmpty()) {
            fetchDetailedWeather(city);
        }
    }

    private void fetchDetailedWeather(String city) {
        progressBar.setVisibility(View.VISIBLE);
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            HttpURLConnection conn = null;
            try {
                String encodedLocation = URLEncoder.encode(city, "UTF-8");
                String apiUrl = "https://api.openweathermap.org/data/2.5/weather?q=" + encodedLocation + "&appid=" + API_KEY + "&units=metric";
                URL url = new URL(apiUrl);
                conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                int responseCode = conn.getResponseCode();
                InputStream inputStream = (responseCode == HttpURLConnection.HTTP_OK) ? conn.getInputStream() : conn.getErrorStream();
                BufferedReader in = new BufferedReader(new InputStreamReader(inputStream));
                String response = in.readLine();
                in.close();

                if (responseCode != HttpURLConnection.HTTP_OK) {
                    JSONObject errorJson = new JSONObject(response);
                    throw new Exception(errorJson.getString("message"));
                }

                JSONObject json = new JSONObject(response);

                // --- Parsing all the new data into final variables ---
                final String finalCityName = json.getString("name");
                
                JSONObject wind = json.getJSONObject("wind");
                final double finalWindSpeed = wind.getDouble("speed");
                final int finalWindDeg = wind.getInt("deg");

                JSONObject clouds = json.getJSONObject("clouds");
                final int finalCloudiness = clouds.getInt("all");

                String rainInfoValue = "Rain (last 1h): 0 mm";
                if (json.has("rain") && json.getJSONObject("rain").has("1h")) {
                    rainInfoValue = "Rain (last 1h): " + json.getJSONObject("rain").getDouble("1h") + " mm";
                }
                final String finalRainInfo = rainInfoValue;

                JSONObject sys = json.getJSONObject("sys");
                final long finalSunrise = sys.getLong("sunrise");
                final long finalSunset = sys.getLong("sunset");
                final String iconCode = json.getJSONArray("weather").getJSONObject(0).getString("icon");

                final Bitmap iconBitmap = downloadIcon(iconCode);

                handler.post(() -> {
                    // --- Update UI with final data --- 
                    progressBar.setVisibility(View.GONE);
                    locationName.setText(finalCityName);
                    windInfo.setText(String.format(Locale.US, "Wind: %.1f m/s, %d°", finalWindSpeed, finalWindDeg));
                    cloudInfo.setText(String.format(Locale.US, "Cloudiness: %d%%\n%s", finalCloudiness, finalRainInfo));
                    sunInfo.setText(String.format(Locale.US, "Sunrise: %s\nSunset: %s", formatTime(finalSunrise), formatTime(finalSunset)));
                    if(iconBitmap != null) {
                        weatherIcon.setImageBitmap(iconBitmap);
                    }
                });

            } catch (Exception e) {
                e.printStackTrace();
                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    locationName.setText("Error: " + e.getMessage());
                });
            } finally {
                if (conn != null) {
                    conn.disconnect();
                }
            }
        });
    }
    
    private Bitmap downloadIcon(String iconCode) {
        try {
            URL iconUrl = new URL("https://openweathermap.org/img/wn/" + iconCode + "@2x.png");
            HttpURLConnection connection = (HttpURLConnection) iconUrl.openConnection();
            connection.setDoInput(true);
            connection.connect();
            InputStream input = connection.getInputStream();
            return BitmapFactory.decodeStream(input);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private String formatTime(long unixSeconds) {
        Date date = new Date(unixSeconds * 1000L);
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss", Locale.US);
        sdf.setTimeZone(TimeZone.getDefault());
        return sdf.format(date);
    }
}