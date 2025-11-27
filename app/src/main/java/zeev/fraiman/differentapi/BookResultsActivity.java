package zeev.fraiman.differentapi;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BookResultsActivity extends AppCompatActivity implements BookAdapter.OnItemClickListener {

    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private BookAdapter adapter;
    private final List<Book> bookList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_results);

        recyclerView = findViewById(R.id.books_recycler_view);
        progressBar = findViewById(R.id.books_progress_bar);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new BookAdapter(bookList, this);
        recyclerView.setAdapter(adapter);

        String genre = getIntent().getStringExtra("BOOK_GENRE");
        if (genre != null && !genre.isEmpty()) {
            fetchBooks(genre);
        }
    }

    private void fetchBooks(String genre) {
        progressBar.setVisibility(View.VISIBLE);
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            try {
                String encodedGenre = URLEncoder.encode(genre, "UTF-8");
                String apiUrl = "https://gutendex.com/books/?topic=" + encodedGenre;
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
                JSONArray results = json.getJSONArray("results");

                bookList.clear();
                for (int i = 0; i < results.length(); i++) {
                    JSONObject bookJson = results.getJSONObject(i);
                    String title = bookJson.getString("title");
                    JSONArray authors = bookJson.getJSONArray("authors");
                    String author = (authors.length() > 0) ? authors.getJSONObject(0).getString("name") : "Unknown Author";
                    
                    JSONObject formats = bookJson.getJSONObject("formats");
                    String readUrl = formats.optString("text/html", null); // Prefer HTML format

                    if (readUrl != null) { // Only add books that have an HTML version
                        bookList.add(new Book(title, author, readUrl));
                    }
                }

                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    adapter.notifyDataSetChanged();
                    if (bookList.isEmpty()) {
                        Toast.makeText(BookResultsActivity.this, "No books found for this genre.", Toast.LENGTH_LONG).show();
                    }
                });

            } catch (Exception e) {
                e.printStackTrace();
                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(BookResultsActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
            }
        });
    }

    @Override
    public void onItemClick(Book book) {
        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(book.getReadUrl()));
        startActivity(browserIntent);
    }
}
