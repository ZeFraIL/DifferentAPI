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

public class Education extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_education);

        Spinner spinner = findViewById(R.id.spinner_education);

        ArrayAdapter<CharSequence> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item);
        adapter.add("Select an option...");
        adapter.add("Dictionary");
        adapter.add("Astronomy Picture of the Day");
        adapter.add("People in Space");
        adapter.add("On This Day in History"); // New option
        
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Fragment selectedFragment = null;
                switch (position) {
                    case 1: // Dictionary
                        selectedFragment = new DictionarySearchFragment();
                        break;
                    case 2: // Astronomy Picture of the Day
                        selectedFragment = new ApodFragment();
                        break;
                    case 3: // People in Space
                        selectedFragment = new PeopleInSpaceFragment();
                        break;
                    case 4: // On This Day in History
                        selectedFragment = new HistoryFragment(); // We will create this
                        break;
                }

                FragmentManager fragmentManager = getSupportFragmentManager();
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

                if (selectedFragment != null) {
                    fragmentTransaction.replace(R.id.fragment_container_education, selectedFragment);
                } else {
                    Fragment currentFragment = fragmentManager.findFragmentById(R.id.fragment_container_education);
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
