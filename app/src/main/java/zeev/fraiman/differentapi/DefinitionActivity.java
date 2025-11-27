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

public class DefinitionActivity extends AppCompatActivity {

    private TextView wordTitle, definitionText;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_definition);

        wordTitle = findViewById(R.id.word_title);
        definitionText = findViewById(R.id.definition_text);
        progressBar = findViewById(R.id.definition_progress_bar);

        String word = getIntent().getStringExtra("WORD_TO_DEFINE");

        if (word != null && !word.isEmpty()) {
            fetchDefinition(word);
        }
    }

    private void fetchDefinition(String word) {
        progressBar.setVisibility(View.VISIBLE);
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            HttpURLConnection conn = null;
            try {
                String encodedWord = URLEncoder.encode(word, "UTF-8");
                String apiUrl = "https://api.dictionaryapi.dev/api/v2/entries/en/" + encodedWord;
                URL url = new URL(apiUrl);
                conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                int responseCode = conn.getResponseCode();
                InputStream inputStream = (responseCode == 200) ? conn.getInputStream() : conn.getErrorStream();
                
                BufferedReader in = new BufferedReader(new InputStreamReader(inputStream));
                StringBuilder content = new StringBuilder();
                String line;
                while ((line = in.readLine()) != null) {
                    content.append(line);
                }
                in.close();
                String response = content.toString();

                if (responseCode != 200) {
                    JSONObject errorJson = new JSONObject(response);
                    throw new Exception(errorJson.getString("title") + ": " + errorJson.getString("message"));
                }

                // The response is a JSON array, get the first element
                JSONArray jsonArray = new JSONArray(response);
                JSONObject firstResult = jsonArray.getJSONObject(0);

                // Get the word and the first meaning
                final String finalWord = firstResult.getString("word");
                JSONObject firstMeaning = firstResult.getJSONArray("meanings").getJSONObject(0);
                final String partOfSpeech = firstMeaning.getString("partOfSpeech");
                JSONObject firstDefinition = firstMeaning.getJSONArray("definitions").getJSONObject(0);
                final String definition = firstDefinition.getString("definition");

                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    wordTitle.setText(finalWord);
                    String displayText = "(" + partOfSpeech + ")\n\n" + definition;
                    definitionText.setText(displayText);
                });

            } catch (Exception e) {
                e.printStackTrace();
                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    wordTitle.setText("Error for '" + word + "'");
                    definitionText.setText(e.getMessage());
                });
            } finally {
                if (conn != null) {
                    conn.disconnect();
                }
            }
        });
    }
}
