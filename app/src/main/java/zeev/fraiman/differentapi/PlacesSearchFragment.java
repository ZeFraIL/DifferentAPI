package zeev.fraiman.differentapi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class PlacesSearchFragment extends Fragment {

    private EditText radiusInput;
    private Spinner categorySpinner;
    private ActivityResultLauncher<Intent> mapPickerLauncher;
    private String[] categoryValues;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        categoryValues = getResources().getStringArray(R.array.place_categories_values);

        mapPickerLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Intent data = result.getData();
                        double lat = data.getDoubleExtra("PICKED_LAT", 0);
                        double lon = data.getDoubleExtra("PICKED_LON", 0);
                        proceedWithSearch(lat, lon);
                    }
                });
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_places_search, container, false);

        radiusInput = view.findViewById(R.id.radius_input);
        categorySpinner = view.findViewById(R.id.category_spinner);
        Button searchButton = view.findViewById(R.id.search_places_button);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(getContext(),
                R.array.place_categories, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(adapter);

        searchButton.setText("Choose Location on Map");
        searchButton.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), MapPickerActivity.class);
            mapPickerLauncher.launch(intent);
        });

        return view;
    }

    private void proceedWithSearch(double latitude, double longitude) {
        String radiusStr = radiusInput.getText().toString();
        if (TextUtils.isEmpty(radiusStr)) {
            Toast.makeText(getContext(), "Please enter a radius.", Toast.LENGTH_SHORT).show();
            return;
        }

        int radius;
        try {
            radius = Integer.parseInt(radiusStr);
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Invalid radius.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (radius <= 0 || radius > 10000) {
            Toast.makeText(getContext(), "Radius must be between 1 and 10000 meters.", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedCategoryIndex = categorySpinner.getSelectedItemPosition();
        String category = categoryValues[selectedCategoryIndex];

        Intent intent = new Intent(getActivity(), PlacesResultsActivity.class);
        intent.putExtra("LATITUDE", latitude);
        intent.putExtra("LONGITUDE", longitude);
        intent.putExtra("RADIUS", radius);
        intent.putExtra("CATEGORY", category);
        startActivity(intent);
    }
}
