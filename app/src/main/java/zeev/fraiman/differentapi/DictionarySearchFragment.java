package zeev.fraiman.differentapi;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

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

public class DictionarySearchFragment extends Fragment {

    private EditText wordInput;
    private Button searchButton;
    private TextView resultText;
    private ProgressBar progressBar;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dictionary_search, container, false);

        wordInput = view.findViewById(R.id.word_input);
        searchButton = view.findViewById(R.id.search_word_button);
        resultText = view.findViewById(R.id.definition_result_text);
        progressBar = view.findViewById(R.id.dictionary_progress_bar);

        searchButton.setOnClickListener(v -> {
            String word = wordInput.getText().toString().trim();
            if (word.isEmpty()) {
                Toast.makeText(getContext(), "Please enter a word", Toast.LENGTH_SHORT).show();
                return;
            }
            fetchDefinition(word);
        });

        return view;
    }

    private void fetchDefinition(String word) {
        progressBar.setVisibility(View.VISIBLE);
        resultText.setText(""); // Clear previous results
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
                    throw new Exception(errorJson.getString("title") + ":\n" + errorJson.getString("message"));
                }

                JSONArray jsonArray = new JSONArray(response);
                final StringBuilder resultBuilder = new StringBuilder();

                for (int i = 0; i < jsonArray.length(); i++) {
                    JSONObject firstResult = jsonArray.getJSONObject(i);
                    String resultWord = firstResult.getString("word");
                    resultBuilder.append("Word: ").append(resultWord).append("\n\n");

                    JSONArray meanings = firstResult.getJSONArray("meanings");
                    for (int j = 0; j < meanings.length(); j++) {
                        JSONObject meaning = meanings.getJSONObject(j);
                        String partOfSpeech = meaning.getString("partOfSpeech");
                        resultBuilder.append("Part of Speech: ").append(partOfSpeech).append("\n");

                        JSONArray definitions = meaning.getJSONArray("definitions");
                        for (int k = 0; k < definitions.length(); k++) {
                            JSONObject definitionObj = definitions.getJSONObject(k);
                            String definition = definitionObj.getString("definition");
                            resultBuilder.append("- ").append(definition).append("\n");
                        }
                        resultBuilder.append("\n");
                    }
                }

                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    resultText.setText(resultBuilder.toString());
                });

            } catch (Exception e) {
                e.printStackTrace();
                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    resultText.setText("Error: " + e.getMessage());
                });
            } finally {
                if (conn != null) {
                    conn.disconnect();
                }
            }
        });
    }
}
