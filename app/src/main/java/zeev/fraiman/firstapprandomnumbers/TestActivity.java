package zeev.fraiman.firstapprandomnumbers;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import zeev.fraiman.firstapprandomnumbers.databinding.ActivityTestBinding;

public class TestActivity extends AppCompatActivity {

    private Intent takeit;
    private String stNumber;
    private int x;
    private Context context;

    // --- OLD METHOD (findViewById) ---
    // TextView tvTestNumber;
    // RadioButton rbPos, rbNeg, rbZero, rbNothing;
    // Button bTest, bBack;

    // --- NEW METHOD (ViewBinding) ---
    private ActivityTestBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // --- OLD METHOD (findViewById) ---
        // setContentView(R.layout.activity_test);

        // --- NEW METHOD (ViewBinding) ---
        binding = ActivityTestBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (!initComponents()) {
            return;
        }

        // --- ViewBinding usage: binding.bTest ---
        binding.bTest.setOnClickListener(v -> {
            // Reset background colors before evaluating choice
            clearRadioBackgrounds();

            if (binding.rbPos.isChecked() && x > 0) {
                binding.rbPos.setBackgroundColor(Color.GREEN);
            }
            if (binding.rbNeg.isChecked() && x < 0) {
                binding.rbNeg.setBackgroundColor(Color.GREEN);
            }
            if (binding.rbZero.isChecked() && x == 0) {
                binding.rbZero.setBackgroundColor(Color.GREEN);
            }
            if (binding.rbNothing.isChecked()) {
                binding.rbNothing.setBackgroundColor(Color.RED);
            }
        });

        // --- ViewBinding usage: binding.bBack ---
        binding.bBack.setOnClickListener(v -> finish());
    }

    private void clearRadioBackgrounds() {
        binding.rbPos.setBackgroundColor(Color.TRANSPARENT);
        binding.rbNeg.setBackgroundColor(Color.TRANSPARENT);
        binding.rbZero.setBackgroundColor(Color.TRANSPARENT);
        binding.rbNothing.setBackgroundColor(Color.TRANSPARENT);
    }

    private boolean initComponents() {
        context = TestActivity.this;
        takeit = getIntent();

        if (takeit == null || !takeit.hasExtra(AllConstants.KEY_NUMBER)) {
            android.widget.Toast.makeText(context, getString(R.string.invalid_number), android.widget.Toast.LENGTH_SHORT).show();
            finish();
            return false;
        }

        stNumber = takeit.getStringExtra(AllConstants.KEY_NUMBER);

        try {
            x = Integer.parseInt(stNumber);
        } catch (NumberFormatException e) {
            android.widget.Toast.makeText(context, getString(R.string.invalid_number), android.widget.Toast.LENGTH_SHORT).show();
            finish();
            return false;
        }

        android.widget.Toast.makeText(context, stNumber, android.widget.Toast.LENGTH_SHORT).show();

        // --- OLD METHOD (findViewById) ---
        // tvTestNumber = findViewById(R.id.tvTestNumber);
        // rbPos = findViewById(R.id.rbPos);
        // rbNeg = findViewById(R.id.rbNeg);
        // rbZero = findViewById(R.id.rbZero);
        // rbNothing = findViewById(R.id.rbNothing);
        // bTest = findViewById(R.id.bTest);
        // bBack = findViewById(R.id.bBack);

        // --- NEW METHOD (ViewBinding) ---
        binding.tvTestNumber.setText(getString(R.string.number_is) + stNumber);
        return true;
    }
}
