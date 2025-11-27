package zeev.fraiman.differentapi;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HistoryFragment extends Fragment {

    private Button fetchButton;
    private TextView resultText;
    private ProgressBar progressBar;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_history, container, false);

        fetchButton = view.findViewById(R.id.fetch_history_button);
        resultText = view.findViewById(R.id.history_results_text);
        progressBar = view.findViewById(R.id.history_progress_bar);

        fetchButton.setOnClickListener(v -> fetchHistoryForToday());

        return view;
    }

    private void fetchHistoryForToday() {
        progressBar.setVisibility(View.VISIBLE);
        resultText.setText("");

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            try {
                // Get current month and day
                Calendar cal = Calendar.getInstance();
                String month = String.format(Locale.US, "%02d", cal.get(Calendar.MONTH) + 1);
                String day = String.format(Locale.US, "%02d", cal.get(Calendar.DAY_OF_MONTH));

                String apiUrl = String.format("https://api.wikimedia.org/feed/v1/wikipedia/en/onthisday/all/%s/%s", month, day);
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
                final StringBuilder resultBuilder = new StringBuilder();

                // Parse selected events
                if (json.has("selected")) {
                    JSONArray selected = json.getJSONArray("selected");
                    resultBuilder.append("=== Selected Events ===\n\n");
                    for (int i = 0; i < selected.length(); i++) {
                        JSONObject event = selected.getJSONObject(i);
                        resultBuilder.append("Year: ").append(event.getInt("year"))
                                .append("\n").append(event.getString("text")).append("\n\n");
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
                    Toast.makeText(getContext(), "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
            }
        });
    }
}
