package com.example.ex11102;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText etStartNum;
    EditText etStep;
    Button btnNext;
    RadioGroup rgBase;
    RadioButton rbDec, rbBin, rbHex;
    int base, step, startNum;

    public void validateAndMove(View view) {
        String startStr = etStartNum.getText().toString();
        String stepStr = etStep.getText().toString();
        if(!isValidNumber(stepStr)){
            etStep.setError("קלט לא תקין");
            return;
        }
        startNum=convertToInt(startStr);
        step = convertToInt(stepStr);

        base = 0;
        if (rbBin.isChecked() == true) {
            base = 2;
        }
        if (rbDec.isChecked() == true) {
            base = 10;
        }
        if (rbHex.isChecked() == true) {
            base = 16;
        }

        if (base == 0) {
            rbHex.setError("יש לבחור בסיס");
            return;
        } else {
            rbHex.setError(null);
        }

        Intent nextScreen = new Intent(this, SecondActivity.class);
        nextScreen.putExtra("START_NUM", startNum);
        nextScreen.putExtra("STEP", step);
        nextScreen.putExtra("BASE", base);
        startActivity(nextScreen);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rbDec = findViewById(R.id.rbDec);
        rbBin = findViewById(R.id.rbBin);
        rbHex = findViewById(R.id.rbHex);
        btnNext = findViewById(R.id.btnNext);
        etStartNum = findViewById(R.id.etStartNum);
        etStep = findViewById(R.id.etStep);
        rgBase = findViewById(R.id.rgBase);
    }

    @Override
    protected void onResume() {
        super.onResume();
        etStartNum.setText("");
        etStep.setText("");
        rgBase.clearCheck();
        base = 0;
    }

    private boolean isValidNumber(String text) {
        if (text.isEmpty()) {
            return false;
        }

        int startIndex = 0;
        if (text.charAt(0) == '-') {
            if (text.length() == 1) {
                return false;
            }
            startIndex = 1;
        }

        for (int i = startIndex; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch < '0' || ch > '9') {
                return false;
            }
        }

        if (text.length() - startIndex > 9) {
            return false;
        }

        return true;
    }

    private int convertToInt(String text) {
        int sum = 0;
        int startIndex = 0;
        boolean negative = false;

        if (text.charAt(0) == '-') {
            negative = true;
            startIndex = 1;
        }

        for (int i = startIndex; i < text.length(); i++) {
            int digit = text.charAt(i) - '0';
            sum = sum * 10 + digit;
        }

        if (negative) {
            return -sum;
        }
        return sum;
    }
}