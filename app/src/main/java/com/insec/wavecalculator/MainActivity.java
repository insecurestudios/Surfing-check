package com.insec.wavecalculator;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

    User user = new User();

    private Spinner beachChosen, surfAbility, windDirection, waveDirection;
    private EditText waveHeight, wavePeriod, windSpeed;
    private TextView display;

    // onCreate is when app is started
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        // Grabs the xml layout instructions
        beachChosen = findViewById(R.id.beachChosen);
        surfAbility = findViewById(R.id.surfAbility);
        windDirection = findViewById(R.id.windDirection);
        waveDirection = findViewById(R.id.waveDirection);
        waveHeight = findViewById(R.id.waveHeight);
        wavePeriod = findViewById(R.id.wavePeriod);
        windSpeed = findViewById(R.id.windSpeed);
        display = findViewById(R.id.display);
        Button calculate = findViewById(R.id.calculate);

        String[] directions = {"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
        setItems(beachChosen, new String[]{"Peguera", "Son Serra de Marina", "Can Pastilla",
                "Sa Rapita", "Cala Mesquida", "Canyamel", "Cala Mayor"});
        setItems(surfAbility, new String[]{"Beginner", "Intermediate", "Advanced"});
        setItems(windDirection, directions);
        setItems(waveDirection, directions);

        calculate.setOnClickListener(v -> {

            // Feed typed text into backend before checking it
            user.setWaveHeight(waveHeight.getText().toString());
            user.setWavePeriod(wavePeriod.getText().toString());
            user.setWindSpeed(windSpeed.getText().toString());

            if (user.allFieldsEntered()) {
                user.calculate(
                        (String) beachChosen.getSelectedItem(),
                        (String) surfAbility.getSelectedItem(),
                        (String) windDirection.getSelectedItem(),
                        (String) waveDirection.getSelectedItem());
                display.setText(user.displayText());
            } else {
                display.setText("Please enter valid numeric values in all fields.");
            }
        });
    }

    // Sets all items to default state
    private void setItems(Spinner spinner, String[] items) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, items);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }
}
