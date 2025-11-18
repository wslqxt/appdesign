package com.example.zhihu.ui.activity;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.zhihu.databinding.ActivitySettingContainerBinding;

public class SettingContainerActivity extends AppCompatActivity {

    private ActivitySettingContainerBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySettingContainerBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar();
        loadFragment();
    }

    private void setupToolbar() {
        binding.backButton.setOnClickListener(v -> onBackPressed());
    }

    private void loadFragment() {
        String fragmentClassName = getIntent().getStringExtra("fragment_class");
        String title = getIntent().getStringExtra("title");

        if (title != null) {
            binding.toolbarTitle.setText(title);
        }

        if (fragmentClassName != null) {
            try {
                Class<?> fragmentClass = Class.forName(fragmentClassName);
                Fragment fragment = (Fragment) fragmentClass.newInstance();
                getSupportFragmentManager().beginTransaction()
                        .replace(binding.fragmentContainer.getId(), fragment)
                        .commit();
            } catch (Exception e) {
                e.printStackTrace();
                finish();
            }
        }
    }
}
