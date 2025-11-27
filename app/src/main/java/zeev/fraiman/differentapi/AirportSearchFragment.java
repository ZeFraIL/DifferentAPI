package zeev.fraiman.differentapi;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class AirportSearchFragment extends Fragment {

    private EditText fromCityInput, toCityInput;
    private Button searchButton;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_airport_search, container, false);

        fromCityInput = view.findViewById(R.id.from_city_input);
        toCityInput = view.findViewById(R.id.to_city_input);
        searchButton = view.findViewById(R.id.search_airports_button);

        searchButton.setOnClickListener(v -> {
            String fromCity = fromCityInput.getText().toString();
            String toCity = toCityInput.getText().toString();

            if (fromCity.isEmpty() || toCity.isEmpty()) {
                Toast.makeText(getContext(), "Please enter both cities", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(getActivity(), AirportResultsActivity.class);
            intent.putExtra("FROM_CITY", fromCity);
            intent.putExtra("TO_CITY", toCity);
            startActivity(intent);
        });

        return view;
    }
}
