package com.example.taburnal_final_project;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etCost;
    private SeekBar seekTip;
    private TextView txtTipAmount, txtMin, txtMax;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etCost = findViewById(R.id.etCost);
        seekTip = findViewById(R.id.seekTip);
        txtTipAmount = findViewById(R.id.txtTipAmount);
        txtMin = findViewById(R.id.txtMin);
        txtMax = findViewById(R.id.txtMax);
        Button btnCalculate = findViewById(R.id.btnCalculate);
        TextView txtSeekValue = findViewById(R.id.txtSeekValue);

        txtMin.setText("0%");
        txtMax.setText("100%");
        seekTip.setProgress(0);

        seekTip.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                txtSeekValue.setText(progress + "%");
                txtSeekValue.post(() -> {
                    float thumbPos = (seekBar.getWidth() - seekBar.getPaddingStart() - seekBar.getPaddingEnd())
                            * progress / seekBar.getMax();
                    txtSeekValue.setTranslationX(thumbPos - txtSeekValue.getWidth() / 2);
                });
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        });

        btnCalculate.setOnClickListener(v -> calculateTip(seekTip.getProgress()));
    }

    private void calculateTip(int tipPercent) {
        String costStr = etCost.getText().toString().trim();

        if (costStr.isEmpty()) {
            txtTipAmount.setText("0.00");
            return;
        }

        try {
            double cost = Double.parseDouble(costStr);
            double tipAmount = cost * tipPercent / 100.0;
            txtTipAmount.setText(String.format("%.2f", tipAmount));
        } catch (NumberFormatException e) {
            txtTipAmount.setText("0.00");
        }
    }
}
