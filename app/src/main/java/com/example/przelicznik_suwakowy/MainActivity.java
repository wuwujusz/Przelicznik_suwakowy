package com.example.przelicznik_suwakowy;

import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private SeekBar weightscroler;
    private TextView weightKG, resultLBS;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        weightscroler = findViewById(R.id.weightscroler);
        weightKG = findViewById(R.id.weightKG);
        resultLBS = findViewById(R.id.resultLBS);

        weightscroler.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                weightKG.setText("Waga: " + progress + " kg");

                double lbs = progress * 2.20462;

                resultLBS.setText(String.format(Locale.getDefault(), "%.2f lbs", lbs));
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }
}