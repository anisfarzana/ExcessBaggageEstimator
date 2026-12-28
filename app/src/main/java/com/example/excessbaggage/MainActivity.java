package com.example.excessbaggage;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etWeight, etRate;
    private RadioButton rbEconomy;
    private TextView tvExcessWeight, tvExcessCharge, tvTotalPayable;

    // Replace with your actual GitHub URL
    private static final String APP_URL = "https://github.com/anisfarzana/ExcessBaggageEstimator";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        etWeight = findViewById(R.id.etWeight);
        etRate = findViewById(R.id.etRate);
        rbEconomy = findViewById(R.id.rbEconomy);
        tvExcessWeight = findViewById(R.id.tvExcessWeight);
        tvExcessCharge = findViewById(R.id.tvExcessCharge);
        tvTotalPayable = findViewById(R.id.tvTotalPayable);

        Button btnCalculate = findViewById(R.id.btnCalculate);
        btnCalculate.setOnClickListener(v -> calculateBaggageFee());
    }

    private void calculateBaggageFee() {
        String weightStr = etWeight.getText() != null ? etWeight.getText().toString().trim() : "";
        String rateStr = etRate.getText() != null ? etRate.getText().toString().trim() : "";

        // Input validation (Good Design Practice)
        if (weightStr.isEmpty()) {
            etWeight.setError("Please enter baggage weight");
            etWeight.requestFocus();
            return;
        }
        if (rateStr.isEmpty()) {
            etRate.setError("Please enter excess rate per kg");
            etRate.requestFocus();
            return;
        }

        double weight = Double.parseDouble(weightStr);
        double rate = Double.parseDouble(rateStr);

        if (weight < 0 || rate < 0) {
            Toast.makeText(this, "Values cannot be negative", Toast.LENGTH_SHORT).show();
            return;
        }

        // Allowance: Economy = 20 kg, Business = 40 kg
        double allowance = rbEconomy.isChecked() ? 20.0 : 40.0;
        double excessWeight = Math.max(0.0, weight - allowance);
        double excessCharge = excessWeight * rate;
        double totalPayable = excessCharge + (excessCharge * 0.08);

        tvExcessWeight.setText(String.format("Excess Baggage Weight: %.2f kg", excessWeight));
        tvExcessCharge.setText(String.format("Excess Baggage Charge: RM %.2f", excessCharge));
        tvTotalPayable.setText(String.format("Total Amount Payable (incl. 8%% tax): RM %.2f", totalPayable));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_share) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Excess Baggage Fee Estimator App");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Check out my Excess Baggage Fee Estimator app: " + APP_URL);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
            return true;
        } else if (id == R.id.action_about) {
            startActivity(new Intent(this, AboutActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}