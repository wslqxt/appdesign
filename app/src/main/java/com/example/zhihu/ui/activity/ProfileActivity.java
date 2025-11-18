package com.example.zhihu.ui.activity;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.zhihu.R;
import com.example.zhihu.database.DatabaseHelper;
import com.example.zhihu.databinding.ActivityProfileBinding;
import com.example.zhihu.util.SessionManager;

public class ProfileActivity extends AppCompatActivity {
    private ActivityProfileBinding binding;
    private SessionManager sessionManager;
    private DatabaseHelper dbHelper;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        sessionManager = new SessionManager(this);
        dbHelper = new DatabaseHelper(this);
        
        updateUI();
        setupListeners();
    }
    
    private void updateUI() {
        if (sessionManager.isLoggedIn()) {
            // 已登录状态
            showUserInfo();
            // 显示登出和删除账号按钮，隐藏登录按钮
            binding.btnLogout.setVisibility(View.VISIBLE);
            binding.btnDeleteAccount.setVisibility(View.VISIBLE);
            binding.btnLogin.setVisibility(View.GONE);
        } else {
            // 未登录状态
            showLoginPrompt();
            // 显示登录和注册按钮，隐藏登出和删除账号按钮
            binding.btnLogin.setVisibility(View.VISIBLE);
            binding.btnSignup.setVisibility(View.VISIBLE);
            binding.btnLogout.setVisibility(View.GONE);
            binding.btnDeleteAccount.setVisibility(View.GONE);
        }
    }
    
    private void showUserInfo() {
        // 显示用户信息
        String username = sessionManager.getUsername();
        String email = sessionManager.getEmail();
        
        // 设置用户名和邮箱
        binding.tvProfileName.setText(username);
        binding.tvProfileBio.setText(email);
        
        // TODO: 从数据库或服务器获取实际的统计数据
        // 这里先使用默认值，后续可以扩展
    }
    
    private void showLoginPrompt() {
        // 显示未登录提示
        binding.tvProfileName.setText("未登录");
        binding.tvProfileBio.setText("登录后体验更多功能");
        
        // 重置统计数据
        binding.tvFollowCountProfile.setText("0");
        binding.tvFollowerCount.setText("0");
        binding.tvAgreeCountProfile.setText("0");
    }
    
    private void setupListeners() {
        // 返回按钮
        binding.ivBack.setOnClickListener(v -> finish());
        
//        // 编辑资料
//        binding.tvedit.setOnClickListener(v -> {
//            if (sessionManager.isLoggedIn()) {
//                Intent intent = new Intent(ProfileActivity.this, EditProfileActivity.class);
//                startActivity(intent);
//            } else {
//                // 未登录，跳转到登录页面
//                startActivity(new Intent(this, LoginActivity.class));
//            }
//        });
        
        // 设置
        binding.ivSettings.setOnClickListener(v -> {
            if (sessionManager.isLoggedIn()) {
                Intent intent = new Intent(ProfileActivity.this, ProfileSettingsActivity.class);
                startActivity(intent);
            } else {
                startActivity(new Intent(this, LoginActivity.class));
            }
        });
        
        // 头像点击 - 更换头像或查看大图
        binding.ivProfileAvatar.setOnClickListener(v -> {
            if (!sessionManager.isLoggedIn()) {
                startActivity(new Intent(this, LoginActivity.class));
                return;
            }
            // TODO: 实现头像选择/查看功能
            new AlertDialog.Builder(this)
                .setTitle("头像")
                .setMessage("头像功能开发中")
                .setPositiveButton("确定", null)
                .show();
        });
        
        // 关注数点击 - 查看关注列表
        binding.llFollow.setOnClickListener(v -> {
            if (!sessionManager.isLoggedIn()) {
                startActivity(new Intent(this, LoginActivity.class));
                return;
            }
            // TODO: 跳转到关注列表页面
            new AlertDialog.Builder(this)
                .setTitle("关注列表")
                .setMessage("关注列表功能开发中")
                .setPositiveButton("确定", null)
                .show();
        });
        
        // 粉丝数点击 - 查看粉丝列表
        binding.llFollower.setOnClickListener(v -> {
            if (!sessionManager.isLoggedIn()) {
                startActivity(new Intent(this, LoginActivity.class));
                return;
            }
            // TODO: 跳转到粉丝列表页面
            new AlertDialog.Builder(this)
                .setTitle("粉丝列表")
                .setMessage("粉丝列表功能开发中")
                .setPositiveButton("确定", null)
                .show();
        });
        
        // 获赞数点击 - 查看获赞详情
        binding.llAgree.setOnClickListener(v -> {
            if (!sessionManager.isLoggedIn()) {
                startActivity(new Intent(this, LoginActivity.class));
                return;
            }
            // TODO: 跳转到获赞详情页面
            new AlertDialog.Builder(this)
                .setTitle("获赞详情")
                .setMessage("获赞详情功能开发中")
                .setPositiveButton("确定", null)
                .show();
        });
        
        // 登录按钮
        binding.btnLogin.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            startActivity(intent);
        });
        
        // 注册按钮
        binding.btnSignup.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, SignUpActivity.class);
            startActivity(intent);
        });
        
        // 登出按钮
        binding.btnLogout.setOnClickListener(v -> logout());
        
        // 删除账号按钮
        binding.btnDeleteAccount.setOnClickListener(v -> deleteAccount());
    }
    
    private void logout() {
        new AlertDialog.Builder(this)
            .setTitle("退出登录")
            .setMessage("确定要退出登录吗？")
            .setPositiveButton("确定", (dialog, which) -> {
                sessionManager.logout();
                updateUI();
                finish();
            })
            .setNegativeButton("取消", null)
            .show();
    }
    
    private void deleteAccount() {
        new AlertDialog.Builder(this)
            .setTitle("删除账号")
            .setMessage("确定要删除账号吗？此操作不可恢复！")
            .setPositiveButton("确定", (dialog, which) -> {
                String username = sessionManager.getUsername();
                SQLiteDatabase db = dbHelper.getWritableDatabase();
                int rows = db.delete("account_data", "account=?", new String[]{username});
                
                if (rows > 0) {
                    sessionManager.logout();
                    new AlertDialog.Builder(this)
                        .setTitle("成功")
                        .setMessage("账号已删除")
                        .setPositiveButton("确定", (d, w) -> {
                            finish();
                        })
                        .show();
                }
                db.close();
            })
            .setNegativeButton("取消", null)
            .show();
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        updateUI(); // 重新检查登录状态
    }
    
    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        // singleTop模式下，Activity已存在时会调用此方法
        updateUI(); // 刷新UI状态
    }
}