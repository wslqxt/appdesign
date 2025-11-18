package com.example.zhihu.ui.activity;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.zhihu.R;
import com.example.zhihu.database.DatabaseHelper;
import com.example.zhihu.databinding.ActivityLoginsignupBinding;

/**
 * 注册Activity
 */
public class SignUpActivity extends AppCompatActivity {
    
    private DatabaseHelper dbHelper;
    private ActivityLoginsignupBinding binding;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginsignupBinding.inflate(getLayoutInflater());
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
        // 注册按钮
        binding.signupButton.setOnClickListener(v -> {
            String email = binding.signupEmailEdit.getText().toString().trim();
            String account = binding.signupAccountEdit.getText().toString().trim();
            String password = binding.signupPasswordEdit.getText().toString().trim();
            signUp(email, account, password);
        });
        
        // 已有账号，跳转登录
        binding.alreadyText.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
    
    private void signUp(String email, String account, String password) {
        if (email.isEmpty() || account.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "请填写完整信息", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // 验证邮箱格式
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "请输入有效的邮箱地址", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // 验证密码长度
        if (password.length() < 6) {
            Toast.makeText(this, "密码长度至少6位", Toast.LENGTH_SHORT).show();
            return;
        }
        
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        
        // 先检查账号是否已存在
        android.database.Cursor cursor = db.query("account_data", null, 
            "account=?", new String[]{account}, null, null, null);
        
        if (cursor.moveToFirst()) {
            cursor.close();
            db.close();
            Toast.makeText(this, "账号已存在，请直接登录", Toast.LENGTH_SHORT).show();
            return;
        }
        cursor.close();
        
        // 插入新账号
        ContentValues values = new ContentValues();
        values.put("account", account);
        values.put("email", email);
        values.put("password", password);
        
        long result = db.insert("account_data", null, values);
        db.close();
        
        if (result != -1) {
            new AlertDialog.Builder(this)
                .setTitle("注册成功")
                .setMessage("账户创建成功！\n账号：" + account + "\n密码已保存，可直接登录")
                .setCancelable(false)
                .setPositiveButton("确定", (dialog, which) -> {
                    // 注册成功后关闭页面，返回到登录页或Profile页
                    finish();
                })
                .show();
        } else {
            Toast.makeText(this, "注册失败，请重试", Toast.LENGTH_SHORT).show();
        }
    }
}