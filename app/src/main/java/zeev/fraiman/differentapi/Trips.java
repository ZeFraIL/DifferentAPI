package zeev.fraiman.differentapi;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class Trips extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trips);

        Spinner spinner = findViewById(R.id.spinner_trips);

        ArrayAdapter<CharSequence> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item);
        adapter.add("Select an option...");
        adapter.add("Weather Forecast");
        adapter.add("Currency Exchange Rates");
        adapter.add("Airport Information"); // New option
        
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Fragment selectedFragment = null;
                switch (position) {
                    case 1: // Weather Forecast
                        selectedFragment = new WeatherOptionsFragment();
                        break;
                    case 2: // Currency Exchange Rates
                        selectedFragment = new CurrencyConverterFragment();
                        break;
                    case 3: // Airport Information
                        selectedFragment = new AirportSearchFragment(); // We will create this fragment
                        break;
                }

                FragmentManager fragmentManager = getSupportFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                if (selectedFragment != null) {
                    fragmentTransaction.replace(R.id.fragment_container_trips, selectedFragment);
                } else {
                    Fragment currentFragment = fragmentManager.findFragmentById(R.id.fragment_container_trips);
                    if (currentFragment != null) {
                        fragmentTransaction.remove(currentFragment);
                    }
                }
                fragmentTransaction.commit();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Interface callback
            }
        });
    }
}
