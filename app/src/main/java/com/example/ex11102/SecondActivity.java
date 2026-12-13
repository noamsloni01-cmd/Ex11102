package com.example.ex11102;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    Spinner spSeries;
    TextView tvDetails;
    Button btnBack;

    String[] seriesArray = new String[20];
    int startNum, step, base;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        spSeries = findViewById(R.id.spSeries);
        tvDetails = findViewById(R.id.tvDetails);
        btnBack = findViewById(R.id.btnBack);

        Intent incomingIntent = getIntent();
        startNum = incomingIntent.getIntExtra("START_NUM", 0);
        step = incomingIntent.getIntExtra("STEP", 1);
        base = incomingIntent.getIntExtra("BASE", 10);

        for (int i = 0; i < seriesArray.length; i++) {
            int currentVal = startNum + (i * step);
            seriesArray[i] = Integer.toString(currentVal, base).toUpperCase();
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(
                this,
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                seriesArray
        );
        spSeries.setAdapter(adapter);
        spSeries.setOnItemSelectedListener(this);
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        int chosenVal = startNum + (position * step);

        String decStr = Integer.toString(chosenVal, 10);
        String binStr = Integer.toString(chosenVal, 2);
        String hexStr = Integer.toString(chosenVal, 16).toUpperCase();

        int onesCount = 0;
        for (int j = 0; j < binStr.length(); j++) {
            if (binStr.charAt(j) == '1') {
                onesCount++;
            }
        }

        String parityText;
        if (chosenVal % 2 == 0) {
            parityText = "זוגי";
        } else {
            parityText = "אי-זוגי";
        }

        tvDetails.setText(
                "תעודת זהות למספר:\n\n" +
                        "• עשרוני (DEC): " + decStr + "\n\n" +
                        "• בינארי (BIN): " + binStr + "\n\n" +
                        "• הקסדצימלי (HEX): " + hexStr + "\n\n" +
                        "• זוגיות: " + parityText + "\n\n" +
                        "• ביטים דולקים (1): " + onesCount
        );
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
    }

    public void goBack(View view) {
        finish();
    }
}