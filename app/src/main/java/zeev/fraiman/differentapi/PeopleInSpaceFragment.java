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
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PeopleInSpaceFragment extends Fragment {

    private Button fetchButton;
    private TextView peopleListText;
    private ProgressBar progressBar;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_people_in_space, container, false);

        fetchButton = view.findViewById(R.id.fetch_people_button);
        peopleListText = view.findViewById(R.id.people_list_text);
        progressBar = view.findViewById(R.id.people_progress_bar);

        fetchButton.setOnClickListener(v -> fetchPeopleInSpace());

        return view;
    }

    private void fetchPeopleInSpace() {
        progressBar.setVisibility(View.VISIBLE);
        peopleListText.setText("");

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            try {
                URL url = new URL("http://api.open-notify.org/astros.json");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String response = in.readLine();
                in.close();

                JSONObject json = new JSONObject(response);
                int number = json.getInt("number");
                JSONArray people = json.getJSONArray("people");

                final StringBuilder resultBuilder = new StringBuilder();
                resultBuilder.append("Total people in space right now: ").append(number).append("\n\n");

                for (int i = 0; i < people.length(); i++) {
                    JSONObject person = people.getJSONObject(i);
                    String name = person.getString("name");
                    String craft = person.getString("craft");
                    resultBuilder.append(name).append(" (onboard ").append(craft).append(")\n");
                }

                handler.post(() -> {
                    progressBar.setVisibility(View.GONE);
                    peopleListText.setText(resultBuilder.toString());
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
