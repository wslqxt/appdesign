package com.example.zhihu.ui.activity;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.zhihu.R;
import com.example.zhihu.databinding.ActivityLoginuserBinding;

public class LoginUserActivity extends AppCompatActivity {
    private ActivityLoginuserBinding vb;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        vb=ActivityLoginuserBinding.inflate(getLayoutInflater());
        setContentView(vb.getRoot());
    }
}