package zeev.fraiman.firstapprandomnumbers;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.SeekBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import zeev.fraiman.firstapprandomnumbers.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    int up = 9, down = -up, x;

    // --- OLD METHOD (findViewById) ---
    // TextView tvNumber, tvRange;
    // Button bMakeNumber, bGoTest;
    // ImageView ivPic;
    // SeekBar sbRange;

    // --- NEW METHOD (ViewBinding) ---
    private ActivityMainBinding binding;

    private Context context;
    private CountDownTimer countDownTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // --- OLD METHOD (findViewById) ---
        // setContentView(R.layout.activity_main);

        // --- NEW METHOD (ViewBinding) ---
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        initComponents();

        updateRangeDisplay(binding.sbRange.getProgress());

        // --- ViewBinding usage: binding.sbRange ---
        binding.sbRange.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                down = -progress;
                up = progress;
                updateRangeDisplay(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        // --- ViewBinding usage: binding.bMakeNumber ---
        binding.bMakeNumber.setOnClickListener(v -> {
            x = (int) (Math.random() * ((up - down) + 1)) + down;

            // --- ViewBinding usage: binding.ivPic ---
            if (binding.ivPic.getVisibility() == View.INVISIBLE)
                binding.ivPic.setVisibility(View.VISIBLE);

            binding.bMakeNumber.setEnabled(false);

            if (countDownTimer != null) {
                countDownTimer.cancel();
            }

            countDownTimer = new CountDownTimer(2000, 1000) {
                @Override
                public void onFinish() {
                    binding.bMakeNumber.setEnabled(true);
                }

                @Override
                public void onTick(long millisUntilFinished) {

                }
            }.start();

            // --- ViewBinding usage: binding.tvNumber ---
            binding.tvNumber.setText(getString(R.string.number_is) + x);
            if (x > 0) {
                Toast.makeText(context,
                        getString(R.string.positive_number), Toast.LENGTH_SHORT).show();
                binding.ivPic.setImageResource(R.drawable.positive);
            }
            if (x < 0) {
                Toast.makeText(context,
                        getString(R.string.negative_number), Toast.LENGTH_SHORT).show();
                binding.ivPic.setImageResource(R.drawable.negative);
            }
            if (x == 0) {
                Toast.makeText(context,
                        getString(R.string.zero), Toast.LENGTH_SHORT).show();
                binding.ivPic.setImageResource(R.drawable.zero);
            }
        });

        // --- ViewBinding usage: binding.bGoTest ---
        binding.bGoTest.setOnClickListener(v -> {
            Intent goTest = new Intent(context, TestActivity.class);
            goTest.putExtra(AllConstants.KEY_NUMBER, "" + x);
            startActivity(goTest);
        });

    }

    private void updateRangeDisplay(int progress) {
        binding.tvRange.setText(getString(R.string.range_is, progress, progress));
    }

    private void initComponents() {
        // --- OLD METHOD (findViewById) ---
        // tvNumber = findViewById(R.id.tvNumber);
        // tvRange = findViewById(R.id.tvRange);
        // bMakeNumber = findViewById(R.id.bMakeNumber);
        // ivPic = findViewById(R.id.ivPic);
        // sbRange = findViewById(R.id.sbRange);
        // bGoTest = findViewById(R.id.bGoTest);

        context = MainActivity.this;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}
