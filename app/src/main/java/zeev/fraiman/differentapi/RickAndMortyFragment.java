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
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RickAndMortyFragment extends Fragment {

    private Button fetchButton;
    private ImageView characterImage;
    private TextView characterInfoText;
    private ProgressBar progressBar;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_rick_and_morty, container, false);

        fetchButton = view.findViewById(R.id.fetch_character_button);
        characterImage = view.findViewById(R.id.character_image);
        characterInfoText = view.findViewById(R.id.character_info_text);
        progressBar = view.findViewById(R.id.character_progress_bar);

        fetchButton.setOnClickListener(v -> fetchRandomCharacter());

        return view;
    }

    private void fetchRandomCharacter() {
        progressBar.setVisibility(View.VISIBLE);
        characterImage.setVisibility(View.GONE);
        characterInfoText.setText("");

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            try {
                // First, get the total number of characters
                URL infoUrl = new URL("https://rickandmortyapi.com/api/character");
                HttpURLConnection infoConn = (HttpURLConnection) infoUrl.openConnection();
                infoConn.setRequestMethod("GET");

                BufferedReader infoIn = new BufferedReader(new InputStreamReader(infoConn.getInputStream()));
                StringBuilder infoContent = new StringBuilder();
                String infoLine;
                while ((infoLine = infoIn.readLine()) != null) {
                    infoContent.append(infoLine);
                }
                infoIn.close();
                infoConn.disconnect();

                JSONObject infoJson = new JSONObject(infoContent.toString());
                int characterCount = infoJson.getJSONObject("info").getInt("count");

                // Now, get a random character
                int randomId = new Random().nextInt(characterCount) + 1;
                URL charUrl = new URL("https://rickandmortyapi.com/api/character/" + randomId);
                HttpURLConnection charConn = (HttpURLConnection) charUrl.openConnection();
                charConn.setRequestMethod("GET");

                BufferedReader charIn = new BufferedReader(new InputStreamReader(charConn.getInputStream()));
                StringBuilder charContent = new StringBuilder();
                String charLine;
                while ((charLine = charIn.readLine()) != null) {
                    charContent.append(charLine);
                }
                charIn.close();
                charConn.disconnect();

                JSONObject charJson = new JSONObject(charContent.toString());

                final String name = charJson.getString("name");
                final String status = charJson.getString("status");
                final String species = charJson.getString("species");
                final String imageUrl = charJson.getString("image");

                // Download the image
                final Bitmap imageBitmap = downloadImage(imageUrl);

                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    characterImage.setVisibility(View.VISIBLE);
                    if (imageBitmap != null) {
                        characterImage.setImageBitmap(imageBitmap);
                    }
                    String infoText = name + "\nStatus: " + status + "\nSpecies: " + species;
                    characterInfoText.setText(infoText);
                });

            } catch (Exception e) {
                e.printStackTrace();
                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(getContext(), "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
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
