package net.bc100dev.exppatch.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import android.widget.Toast;

import net.bc100dev.exppatch.app.AppItem;
import net.bc100dev.exppatch.app.AppListViewAdapter;
import net.bc100dev.exppatch.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;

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
        binding.btmAppList.setOnClickListener((v) -> btmActionPerform(binding.btmAppList));
        binding.btmSettings.setOnClickListener((v) -> btmActionPerform(binding.btmSettings));
        binding.btmBackups.setOnClickListener((v) -> btmActionPerform(binding.btmBackups));
        binding.btmBuilder.setOnClickListener((v) -> btmActionPerform(binding.btmBuilder));
        binding.appList.setAdapter(new AppListViewAdapter(this, new ArrayList<>()));
    }

    private void startup() {
    }

    private void btmActionPerform(View v) {
    }
}