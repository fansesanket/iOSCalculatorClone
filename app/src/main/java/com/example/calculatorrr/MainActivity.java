package com.example.calculatorrr;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private TextView tvHistory;
    private String currentInput = "";
    private String operator = "";
    private double firstValue = Double.NaN;
    private boolean isOperatorClicked = false;

    private DecimalFormat decimalFormat = new DecimalFormat("#.##########");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tv_display);
        tvHistory = findViewById(R.id.tv_history);

        setNumberListeners();
        setOperatorListeners();
        setFunctionListeners();
    }

    private void setNumberListeners() {
        int[] numberIds = {
                R.id.btn_0, R.id.btn_1, R.id.btn_2, R.id.btn_3, R.id.btn_4,
                R.id.btn_5, R.id.btn_6, R.id.btn_7, R.id.btn_8, R.id.btn_9, R.id.btn_dot
        };

        View.OnClickListener listener = v -> {
            Button b = (Button) v;
            if (isOperatorClicked) {
                currentInput = "";
                isOperatorClicked = false;
            }
            if (b.getText().toString().equals(".") && currentInput.contains(".")) {
                return;
            }
            currentInput += b.getText().toString();
            tvDisplay.setText(currentInput);
        };

        for (int id : numberIds) {
            findViewById(id).setOnClickListener(listener);
        }
    }

    private void setOperatorListeners() {
        int[] operatorIds = {R.id.btn_add, R.id.btn_sub, R.id.btn_mul, R.id.btn_div};

        View.OnClickListener listener = v -> {
            if (!currentInput.isEmpty() || !Double.isNaN(firstValue)) {
                if (!Double.isNaN(firstValue) && !isOperatorClicked) {
                    calculate();
                } else {
                    firstValue = Double.parseDouble(currentInput);
                }
                operator = ((Button) v).getText().toString();
                tvHistory.setText(decimalFormat.format(firstValue) + " " + operator);
                isOperatorClicked = true;
            }
        };

        for (int id : operatorIds) {
            findViewById(id).setOnClickListener(listener);
        }

        findViewById(R.id.btn_equal).setOnClickListener(v -> {
            if (!Double.isNaN(firstValue) && !currentInput.isEmpty()) {
                calculate();
                tvHistory.setText("");
                firstValue = Double.NaN;
                operator = "";
            }
        });
    }

    private void setFunctionListeners() {
        findViewById(R.id.btn_ac).setOnClickListener(v -> {
            currentInput = "";
            firstValue = Double.NaN;
            operator = "";
            tvDisplay.setText("0");
            tvHistory.setText("");
        });

        findViewById(R.id.btn_plus_minus).setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                double val = Double.parseDouble(currentInput);
                val = -val;
                currentInput = decimalFormat.format(val);
                tvDisplay.setText(currentInput);
            }
        });

        findViewById(R.id.btn_percent).setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                double val = Double.parseDouble(currentInput);
                val = val / 100;
                currentInput = decimalFormat.format(val);
                tvDisplay.setText(currentInput);
            }
        });
    }

    private void calculate() {
        double secondValue = Double.parseDouble(currentInput);
        switch (operator) {
            case "+":
                firstValue += secondValue;
                break;
            case "−":
                firstValue -= secondValue;
                break;
            case "×":
                firstValue *= secondValue;
                break;
            case "÷":
                if (secondValue != 0) {
                    firstValue /= secondValue;
                } else {
                    tvDisplay.setText("Error");
                    return;
                }
                break;
        }
        currentInput = decimalFormat.format(firstValue);
        tvDisplay.setText(currentInput);
    }
}