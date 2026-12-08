package com.example.roque_androiday2627;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.roque_androiday2627.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        if (savedInstanceState == null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fcvStationContainer, new StationListFragment())
                    .commit();

        }

    }

}
