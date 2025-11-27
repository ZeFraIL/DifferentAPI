package zeev.fraiman.differentapi;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PlacesResultsActivity extends AppCompatActivity implements PlaceAdapter.OnItemClickListener {

    private static final String API_KEY = "89f5926a1c984e3da9d5417c0b4c1a96";

    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private PlaceAdapter adapter;
    private final List<Place> placeList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_places_results);

        recyclerView = findViewById(R.id.places_recycler_view);
        progressBar = findViewById(R.id.places_progress_bar);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PlaceAdapter(placeList, this);
        recyclerView.setAdapter(adapter);

        Intent intent = getIntent();
        double latitude = intent.getDoubleExtra("LATITUDE", 0);
        double longitude = intent.getDoubleExtra("LONGITUDE", 0);
        int radius = intent.getIntExtra("RADIUS", 0);
        String category = intent.getStringExtra("CATEGORY");

        if (latitude != 0 && longitude != 0 && radius != 0 && category != null) {
            fetchPlaces(latitude, longitude, radius, category);
        }
    }

    private void fetchPlaces(double lat, double lon, int radius, String category) {
        progressBar.setVisibility(View.VISIBLE);
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            try {
                String apiUrl = String.format(Locale.US, "https://api.geoapify.com/v2/places?categories=%s&filter=circle:%f,%f,%d&bias=proximity:%f,%f&apiKey=%s",
                        category, lon, lat, radius, lon, lat, API_KEY);
                URL url = new URL(apiUrl);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder content = new StringBuilder();
                String line;
                while ((line = in.readLine()) != null) {
                    content.append(line);
                }
                in.close();
                conn.disconnect();

                JSONObject json = new JSONObject(content.toString());
                JSONArray features = json.getJSONArray("features");

                placeList.clear();
                for (int i = 0; i < features.length(); i++) {
                    JSONObject feature = features.getJSONObject(i);
                    JSONObject properties = feature.getJSONObject("properties");
                    
                    // Use optString to prevent crash if name is missing
                    String name = properties.optString("name", "Unnamed Place"); 
                    String address = properties.optString("address_line2", "No address provided");
                    int distance = properties.getInt("distance");

                    placeList.add(new Place(name, address, distance));
                }

                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    adapter.notifyDataSetChanged();
                    if (placeList.isEmpty()) {
                        Toast.makeText(PlacesResultsActivity.this, "No places found for this category.", Toast.LENGTH_LONG).show();
                    }
                });

            } catch (Exception e) {
                e.printStackTrace();
                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(PlacesResultsActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
            }
        });
    }

    @Override
    public void onItemClick(Place place) {
        new AlertDialog.Builder(this)
                .setTitle(place.getName())
                .setMessage("Address: " + place.getAddress() + "\n\nDistance: " + place.getDistance() + " meters")
                .setPositiveButton("OK", null)
                .show();
    }
}
