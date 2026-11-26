package zeev.fraiman.firstapprandomnumbers;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

import zeev.fraiman.firstapprandomnumbers.databinding.ActivitySplashBinding;

public class SplashActivity extends AppCompatActivity {

    // --- OLD METHOD (findViewById) ---
    // ImageView ivSplashIcon;

    // --- NEW METHOD (ViewBinding) ---
    private ActivitySplashBinding binding;

    private Handler splashHandler;
    private Runnable splashRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // --- OLD METHOD (findViewById) ---
        // setContentView(R.layout.activity_splash);
        // ivSplashIcon = findViewById(R.id.ivSplashIcon);

        // --- NEW METHOD (ViewBinding) ---
        binding = ActivitySplashBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Access view via binding: binding.ivSplashIcon

        splashHandler = new Handler(Looper.getMainLooper());
        splashRunnable = () -> {
            Intent intent = new Intent(SplashActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        };

        splashHandler.postDelayed(splashRunnable, 3000);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (splashHandler != null && splashRunnable != null) {
            splashHandler.removeCallbacks(splashRunnable);
        }
    }
}
