package com.example.zhihu.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.zhihu.R;
import com.example.zhihu.adapter.SettingsAdapter;
import com.example.zhihu.databinding.ActivityProfilesettingsBinding;
import com.example.zhihu.model.SettingItem;
import com.example.zhihu.ui.fragment.settings.AccountManagementFragment;
import com.example.zhihu.ui.fragment.settings.ChangePasswordFragment;
import com.example.zhihu.ui.fragment.settings.PrivacyFragment;

import java.util.ArrayList;
import java.util.List;

public class ProfileSettingsActivity extends AppCompatActivity implements SettingsAdapter.OnSettingClickListener {

    private ActivityProfilesettingsBinding binding;
    private SettingsAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProfilesettingsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar();
        setupRecyclerView();
    }

    private void setupToolbar() {
        binding.backButton.setOnClickListener(v -> onBackPressed());
    }

    private void setupRecyclerView() {
        List<SettingItem> items = createSettingItems();
        
        adapter = new SettingsAdapter(items, this);
        binding.settingsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.settingsRecyclerView.setAdapter(adapter);
    }

    private List<SettingItem> createSettingItems() {
        List<SettingItem> items = new ArrayList<>();

        // Account Settings Section
        items.add(new SettingItem("账号设置"));
        items.add(new SettingItem(R.drawable.ic_edit, "账号管理", AccountManagementFragment.class));
        items.add(new SettingItem(R.drawable.ic_edit, "编辑个人资料", null));
        items.add(new SettingItem(R.drawable.ic_lock, "修改密码", ChangePasswordFragment.class));
        items.add(new SettingItem(R.drawable.ic_privacy, "隐私设置", PrivacyFragment.class));

        // General Settings Section
        items.add(new SettingItem("通用"));
        items.add(new SettingItem(R.drawable.ic_dark_mode, "夜间模式", false));
        items.add(new SettingItem(R.drawable.ic_notifications, "通知设置",
                null));
        items.add(new SettingItem(R.drawable.ic_delete, "清理缓存",
                null));

        // About Section
        items.add(new SettingItem("关于"));
        items.add(new SettingItem(R.drawable.ic_info,
                "关于我们",
                null));
        items.add(new SettingItem(R.drawable.ic_feedback,
                "意见反馈",
                null));
        items.add(new SettingItem(R.drawable.ic_star,
                "为我们评分",
                null));

        return items;
    }

    @Override
    public void onSettingClick(SettingItem item) {
        // Special handling for Edit Profile
        if ("编辑个人资料".equals(item.getTitle())) {
            Intent intent = new Intent(this, EditProfileActivity.class);
            startActivity(intent);
            return;
        }
        
        if (item.getFragmentClass() != null) {
            // Open fragment in container activity
            Intent intent = new Intent(this, SettingContainerActivity.class);
            intent.putExtra("fragment_class", item.getFragmentClass().getName());
            intent.putExtra("title", item.getTitle());
            startActivity(intent);
        } else {
            // Handle other actions
            handleSettingAction(item.getTitle());
        }
    }

    @Override
    public void onSwitchChanged(SettingItem item, boolean isChecked) {
        item.setSwitchState(isChecked);
        
        if (item.getTitle().equals("夜间模式")) {
            Toast.makeText(this, "夜间模式: " + (isChecked ? "开启" : "关闭"), Toast.LENGTH_SHORT).show();
            // TODO: Implement dark mode toggle
        }
    }

    private void handleSettingAction(String title) {
        switch (title) {
            case "清理缓存":
                clearCache();
                break;
            case "关于我们":
            case "意见反馈":
            case "为我们评分":
            case "通知设置":
                Toast.makeText(this, title, Toast.LENGTH_SHORT).show();
                break;
        }
    }

    private void clearCache() {
        // TODO: Implement cache clearing logic
        Toast.makeText(this, "缓存已清理", Toast.LENGTH_SHORT).show();
    }
}