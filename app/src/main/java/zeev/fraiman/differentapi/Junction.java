package zeev.fraiman.differentapi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class Junction extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_junction);
    }

    public void goToEducation(View v) {
        Intent intent = new Intent(this, Education.class);
        startActivity(intent);
    }

    public void goToTrips(View v) {
        Intent intent = new Intent(this, Trips.class);
        startActivity(intent);
    }

    public void goToFreeTime(View v) {
        Intent intent = new Intent(this, FreeTime.class);
        startActivity(intent);
    }

    public void goToSomethingOriginal(View v) {
        Intent intent = new Intent(this, SomethingOriginal.class);
        startActivity(intent);
    }
}