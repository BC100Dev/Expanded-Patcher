package net.bc100dev.exppatch.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import android.os.Bundle;
import android.widget.TextView;

import net.bc100dev.exppatch.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    static {
        System.loadLibrary("exppatch");
    }

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        init();
        startup();
    }

    private void init() {
        // Required call (sadly)
        binding.actionBar.attachToActivity(this);

        TextView tv = binding.sampleText;
        tv.setText(stringFromJNI());
    }

    private void startup() {
    }

    public native String stringFromJNI();
}