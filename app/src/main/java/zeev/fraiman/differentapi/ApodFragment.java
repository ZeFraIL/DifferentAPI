package zeev.fraiman.differentapi;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ApodFragment extends Fragment {

    private static final String NASA_API_KEY = "jj63HE8J4oRdIowTAbYF7NsjGzak57kpRaaacb4n";

    private Button fetchButton;
    private ImageView apodImage;
    private TextView apodDescription;
    private ProgressBar progressBar;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_apod, container, false);

        fetchButton = view.findViewById(R.id.fetch_apod_button);
        apodImage = view.findViewById(R.id.apod_image);
        apodDescription = view.findViewById(R.id.apod_description);
        progressBar = view.findViewById(R.id.apod_progress_bar);

        fetchButton.setOnClickListener(v -> fetchApod());

        return view;
    }

    private void fetchApod() {
        progressBar.setVisibility(View.VISIBLE);
        apodImage.setVisibility(View.GONE);
        apodDescription.setText("");

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            try {
                URL url = new URL("https://api.nasa.gov/planetary/apod?api_key=" + NASA_API_KEY);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String response = in.readLine();
                in.close();

                JSONObject json = new JSONObject(response);

                final String title = json.getString("title");
                final String explanation = json.getString("explanation");
                final String imageUrl = json.getString("url");

                // Download the image
                final Bitmap imageBitmap = downloadImage(imageUrl);

                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    apodImage.setVisibility(View.VISIBLE);
                    if (imageBitmap != null) {
                        apodImage.setImageBitmap(imageBitmap);
                    }
                    apodDescription.setText(title + "\n\n" + explanation);
                });

            } catch (Exception e) {
                e.printStackTrace();
                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(getContext(), "Error fetching APOD: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
            }
        });
    }

    private Bitmap downloadImage(String urlString) {
        try {
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setDoInput(true);
            connection.connect();
            InputStream input = connection.getInputStream();
            return BitmapFactory.decodeStream(input);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
