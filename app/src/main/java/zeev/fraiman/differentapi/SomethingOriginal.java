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

public class SomethingOriginal extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_something_original);

        Spinner spinner = findViewById(R.id.spinner_something_original);

        ArrayAdapter<CharSequence> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item);
        adapter.add("Select an option...");
        adapter.add("Inspirational Quote");
        adapter.add("Random Joke");
        adapter.add("Random Rick & Morty Character"); // New option
        
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Fragment selectedFragment = null;
                switch (position) {
                    case 1: // Inspirational Quote
                        selectedFragment = new QuoteFragment();
                        break;
                    case 2: // Random Joke
                        selectedFragment = new JokeFragment();
                        break;
                    case 3: // Random Rick & Morty Character
                        selectedFragment = new RickAndMortyFragment(); // We will create this
                        break;
                }

                FragmentManager fragmentManager = getSupportFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                if (selectedFragment != null) {
                    fragmentTransaction.replace(R.id.fragment_container_something_original, selectedFragment);
                } else {
                    Fragment currentFragment = fragmentManager.findFragmentById(R.id.fragment_container_something_original);
                    if (currentFragment != null) {
                        fragmentTransaction.remove(currentFragment);
                    }
                }
                fragmentTransaction.commit();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });
    }
}
