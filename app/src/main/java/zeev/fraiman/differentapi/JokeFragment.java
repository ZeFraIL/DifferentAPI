package zeev.fraiman.differentapi;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class JokeFragment extends Fragment {

    private Spinner languageSpinner;
    private Button fetchButton;
    private TextView jokeTextView;
    private ProgressBar progressBar;
    private String[] languageCodes;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        languageCodes = getResources().getStringArray(R.array.joke_languages_codes);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_joke, container, false);

        languageSpinner = view.findViewById(R.id.language_spinner);
        fetchButton = view.findViewById(R.id.fetch_joke_button);
        jokeTextView = view.findViewById(R.id.joke_text_view);
        progressBar = view.findViewById(R.id.joke_progress_bar);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(getContext(),
                R.array.joke_languages, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        languageSpinner.setAdapter(adapter);

        fetchButton.setOnClickListener(v -> fetchRandomJoke());

        return view;
    }

    private void fetchRandomJoke() {
        progressBar.setVisibility(View.VISIBLE);
        jokeTextView.setText("");

        int selectedLangIndex = languageSpinner.getSelectedItemPosition();
        String langCode = languageCodes[selectedLangIndex];

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            try {
                String apiUrl = "https://v2.jokeapi.dev/joke/Any?lang=" + langCode;
                URL url = new URL(apiUrl);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                // Correctly read the entire response stream
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder content = new StringBuilder();
                String line;
                while ((line = in.readLine()) != null) {
                    content.append(line);
                }
                in.close();
                String response = content.toString();

                JSONObject json = new JSONObject(response);

                if (json.getBoolean("error")) {
                    throw new Exception("API returned an error.");
                }

                final String jokeText;
                if ("twopart".equals(json.getString("type"))) {
                    String setup = json.getString("setup");
                    String delivery = json.getString("delivery");
                    jokeText = setup + "\n\n... " + delivery;
                } else {
                    jokeText = json.getString("joke");
                }

                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    jokeTextView.setText(jokeText);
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
}
