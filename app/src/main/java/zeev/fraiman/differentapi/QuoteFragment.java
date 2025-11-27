package zeev.fraiman.differentapi;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class QuoteFragment extends Fragment {

    private Button fetchButton;
    private TextView quoteTextView;
    private ProgressBar progressBar;
    private ConstraintLayout quoteContainer;
    private ImageButton closeQuoteButton;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_quote, container, false);

        fetchButton = view.findViewById(R.id.fetch_quote_button);
        quoteTextView = view.findViewById(R.id.quote_text_view);
        progressBar = view.findViewById(R.id.quote_progress_bar);
        quoteContainer = view.findViewById(R.id.quote_container);
        closeQuoteButton = view.findViewById(R.id.close_quote_button);

        fetchButton.setOnClickListener(v -> fetchRandomQuote());
        closeQuoteButton.setOnClickListener(v -> quoteContainer.setVisibility(View.GONE));

        return view;
    }

    private void fetchRandomQuote() {
        progressBar.setVisibility(View.VISIBLE);
        quoteContainer.setVisibility(View.GONE);

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            try {
                URL url = new URL("https://dummyjson.com/quotes/random");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String response = in.readLine();
                in.close();

                JSONObject json = new JSONObject(response);
                final String quote = json.getString("quote");
                final String author = json.getString("author");

                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    String quoteText = "\"" + quote + "\"\n\n- " + author;
                    quoteTextView.setText(quoteText);
                    quoteContainer.setVisibility(View.VISIBLE);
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
