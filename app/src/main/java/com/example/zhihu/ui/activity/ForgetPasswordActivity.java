package com.example.zhihu.ui.activity;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.zhihu.R;
import com.example.zhihu.database.DatabaseHelper;
import com.example.zhihu.databinding.ActivityLoginforgetBinding;

/**
 * 忘记密码Activity
 */
public class ForgetPasswordActivity extends AppCompatActivity {
    
    private DatabaseHelper dbHelper;
    private ActivityLoginforgetBinding binding;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginforgetBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        // 设置透明状态栏
        getWindow().setStatusBarColor(Color.TRANSPARENT);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        );
        
        dbHelper = new DatabaseHelper(this);
        
        setupListeners();
    }
    
    private void setupListeners() {
        // 重置密码按钮
        binding.forgotButton.setOnClickListener(v -> {
            String email = binding.forgotEmailEdit.getText().toString().trim();
            String account = binding.forgotAccountEdit.getText().toString().trim();
            String newPassword = binding.forgotPasswordEdit.getText().toString().trim();
            String confirmPassword = binding.forgotPasswordEdit1.getText().toString().trim();
            resetPassword(email, account, newPassword, confirmPassword);
        });
        
        // 返回登录按钮
        binding.backToLoginText.setOnClickListener(v -> {
            finish();
        });
    }
    
    @SuppressLint("Range")
    private void resetPassword(String email, String account, String newPassword, String confirmPassword) {
        if (email.isEmpty() || account.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(this, "请填写完整信息", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // 验证邮箱格式
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "请输入有效的邮箱地址", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // 验证密码长度
        if (newPassword.length() < 6) {
            Toast.makeText(this, "密码长度至少6位", Toast.LENGTH_SHORT).show();
            return;
        }
        
        if (!newPassword.equals(confirmPassword)) {
            Toast.makeText(this, "两次密码输入不一致", Toast.LENGTH_SHORT).show();
            return;
        }
        
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("account_data", null, 
            "account=? AND email=?", 
            new String[]{account, email}, 
            null, null, null);
        
        if (cursor.moveToFirst()) {
            // 账号和邮箱匹配，更新密码
            ContentValues values = new ContentValues();
            values.put("password", newPassword);
            
            int rows = db.update("account_data", values, "account=?", new String[]{account});
            
            if (rows > 0) {
                new AlertDialog.Builder(this)
                    .setTitle("重置成功")
                    .setMessage("密码已重置，请使用新密码登录")
                    .setCancelable(false)
                    .setPositiveButton("确定", (dialog, which) -> {
                        finish();
                    })
                    .show();
            }
        } else {
            Toast.makeText(this, "账号与邮箱不匹配，请检查", Toast.LENGTH_SHORT).show();
        }
        
        cursor.close();
        db.close();
    }
}