package zeev.fraiman.differentapi;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import java.util.Locale;

public class WeatherOptionsFragment extends Fragment {

    private FusedLocationProviderClient fusedLocationClient;
    private ActivityResultLauncher<String> requestPermissionLauncher;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity());

        requestPermissionLauncher = registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
            if (isGranted) {
                getCurrentLocation();
            } else {
                Toast.makeText(getContext(), "GPS permission denied.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_weather_options, container, false);

        view.findViewById(R.id.btn_by_location).setOnClickListener(v -> showInputDialog("Tomorrow's Forecast", WeatherReport.class));
        view.findViewById(R.id.btn_by_gps).setOnClickListener(v -> handleGpsClick());
        view.findViewById(R.id.btn_detailed_info).setOnClickListener(v -> showInputDialog("Current Detailed Info", DetailedWeatherActivity.class));

        return view;
    }

    private void handleGpsClick() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            getCurrentLocation();
        } else {
            requestPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION);
        }
    }

    @SuppressLint("MissingPermission")
    private void getCurrentLocation() {
        Toast.makeText(getContext(), "Determining location...", Toast.LENGTH_SHORT).show();
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(requireActivity(), location -> {
                    if (location != null) {
                        String locationString = String.format(Locale.US, "%f,%f", location.getLatitude(), location.getLongitude());
                        launchActivity(WeatherReport.class, "By GPS", locationString);
                    } else {
                        Toast.makeText(getContext(), "Could not determine location.", Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void showInputDialog(String title, Class<?> targetActivity) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(title);
        builder.setMessage("Enter location name:");

        final EditText input = new EditText(getContext());
        builder.setView(input);

        builder.setPositiveButton("OK", (dialog, which) -> {
            String inputText = input.getText().toString();
            if (!inputText.isEmpty()) {
                launchActivity(targetActivity, "By Location Name", inputText);
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private void launchActivity(Class<?> targetActivity, String type, String data) {
        Intent intent = new Intent(getActivity(), targetActivity);
        intent.putExtra("QUERY_TYPE", type);
        intent.putExtra("QUERY_DATA", data);
        startActivity(intent);
    }
}
