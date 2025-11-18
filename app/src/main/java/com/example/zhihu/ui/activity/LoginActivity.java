package com.example.zhihu.ui.activity;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.zhihu.MainActivity;
import com.example.zhihu.R;
import com.example.zhihu.database.DatabaseHelper;
import com.example.zhihu.databinding.ActivityLogindesignBinding;
import com.example.zhihu.util.SessionManager;

/**
 * 登录Activity
 */
public class LoginActivity extends AppCompatActivity {
    
    private ActivityLogindesignBinding vb;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;
    private int loginAttempts = 3;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        vb = ActivityLogindesignBinding.inflate(getLayoutInflater());
        setContentView(vb.getRoot());
        
        // 设置透明状态栏
        getWindow().setStatusBarColor(Color.TRANSPARENT);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        );
        
        initData();
        setupListeners();
    }
    
    private void initData() {
        dbHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);
        
        // 如果记住密码，自动填充
        if (sessionManager.isRememberPassword()) {
            vb.signinAccountEdit.setText(sessionManager.getUsername());
            vb.signinPasswordEdit.setText(sessionManager.getSavedPassword());
            vb.rememberCheck.setChecked(true);
        }
    }
    
    private void setupListeners() {
        // 显示/隐藏密码
        vb.showCheck.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                vb.signinPasswordEdit.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            } else {
                vb.signinPasswordEdit.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
            vb.signinPasswordEdit.setSelection(vb.signinPasswordEdit.getText().length());
        });
        
        // 登录按钮
        vb.signinButton.setOnClickListener(v -> login());
        
        // 注册 - 跳转到注册页面
        vb.createText.setOnClickListener(v -> {
            startActivity(new Intent(this, SignUpActivity.class));
        });
        
        // 忘记密码
        vb.forgot.setOnClickListener(v -> {
            Intent intent = new Intent(this, ForgetPasswordActivity.class);
            startActivity(intent);
        });
    }
    
    private void login() {
        // 获取输入
        String account = vb.signinAccountEdit.getText().toString().trim();
        String password = vb.signinPasswordEdit.getText().toString().trim();
        
        if (account.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "请输入账号和密码", Toast.LENGTH_SHORT).show();
            return;
        }
        
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        // 先检查账号是否存在
        Cursor accountCursor = db.query("account_data", null, 
            "account=?", new String[]{account}, null, null, null);
        
        if (!accountCursor.moveToFirst()) {
            accountCursor.close();
            db.close();
            Toast.makeText(this, "账号不存在，请先注册", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(LoginActivity.this, SignUpActivity.class);
            startActivity(intent);
            return;
        }
        accountCursor.close();
        
        // 验证账号和密码
        Cursor cursor = db.query("account_data", null, 
            "account=? AND password=?", 
            new String[]{account, password}, 
            null, null, null);
        
        if (cursor.moveToFirst()) {
            int emailIndex = cursor.getColumnIndex("email");
            String email = emailIndex != -1 ? cursor.getString(emailIndex) : "";
            
            // 登录成功
            sessionManager.createLoginSession(account, email);
            
            if (vb.rememberCheck.isChecked()) {
                sessionManager.saveCredentials(account, password);
            } else {
                sessionManager.clearSavedCredentials();
            }
            
            Toast.makeText(this, "登录成功", Toast.LENGTH_SHORT).show();
            // 登录成功后直接关闭当前页面，返回上一页（Profile页面）
            finish();
        } else {
            loginAttempts--;
            if (loginAttempts > 0) {
                Toast.makeText(this, "密码错误，剩余" + loginAttempts + "次机会", 
                    Toast.LENGTH_SHORT).show();
            } else {
                showErrorDialog();
            }
        }
        
        cursor.close();
        db.close();
    }
    
    private void showErrorDialog() {
        new AlertDialog.Builder(this)
            .setTitle("登录失败")
            .setMessage("账号或密码错误次数过多，请检查或重新注册")
            .setCancelable(false)
            .setPositiveButton("确定", (dialog, which) -> {
                loginAttempts = 3;
                vb.signinAccountEdit.setText("");
                vb.signinPasswordEdit.setText("");
            })
            .show();
    }
}