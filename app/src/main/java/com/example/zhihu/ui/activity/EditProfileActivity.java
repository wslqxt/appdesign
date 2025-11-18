package com.example.zhihu.ui.activity;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.zhihu.R;
import com.example.zhihu.adapter.ProfileAdapter;
import com.example.zhihu.model.ProfileItem;
import com.example.zhihu.databinding.ActivityEditprofileBinding;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class EditProfileActivity extends AppCompatActivity {

    private ActivityEditprofileBinding vb;
    private ProfileAdapter adapter;
    private List<ProfileItem> profileItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        vb = ActivityEditprofileBinding.inflate(getLayoutInflater());
        setContentView(vb.getRoot());

        initData();
        initListeners();
    }

    /**
     * 初始化数据
     */

    private void initData() {
        profileItems = new ArrayList<>();

        // 添加个人资料项
        profileItems.add(new ProfileItem(
                R.drawable.ic_person,
                "用户名",
                "和栗熏子",
                ProfileItem.TYPE_TEXT
        ));

        profileItems.add(new ProfileItem(
                R.drawable.ic_phone,
                "手机号",
                "188****8888",
                ProfileItem.TYPE_PHONE
        ));

        profileItems.add(new ProfileItem(
                R.drawable.ic_email,
                "邮箱",
                "example@gmail.com",
                ProfileItem.TYPE_EMAIL
        ));

        profileItems.add(new ProfileItem(
                R.drawable.ic_gender,
                "性别",
                "男",
                ProfileItem.TYPE_GENDER
        ));

        profileItems.add(new ProfileItem(
                R.drawable.ic_cake,
                "生日",
                "1990-01-01",
                ProfileItem.TYPE_BIRTHDAY
        ));

        profileItems.add(new ProfileItem(
                R.drawable.ic_location,
                "地区",
                "北京市 朝阳区",
                ProfileItem.TYPE_REGION
        ));
        profileItems.add(new ProfileItem(
                R.drawable.ic_declaration,
                "名言警句",
                "Don't compare your life with others. " +
                        "There's no comparison between the sun and the moon. " +
                        "They shine when it's their time",
                ProfileItem.TYPE_DECLARATION
        ));
        // 设置适配器
        adapter = new ProfileAdapter(this, profileItems);
        vb.lvProfileItems.setAdapter(adapter);
    }

    /**
     * 初始化监听器
     */
    private void initListeners() {
        // 返回按钮
        vb.ivBack.setOnClickListener(v -> finish());

        // 保存按钮
        vb.tvSave.setOnClickListener(v -> saveProfile());

        // 头像点击
        vb.ivAvatar.setOnClickListener(v -> changeAvatar());

        // ListView项点击
        vb.lvProfileItems.setOnItemClickListener((parent, view, position, id) -> {
            ProfileItem item = profileItems.get(position);
            handleItemClick(item, position);
        });
    }

    /**
     * 处理列表项点击
     */
    private void handleItemClick(ProfileItem item, int position) {
        switch (item.getType()) {
            case ProfileItem.TYPE_TEXT:
            case ProfileItem.TYPE_PHONE:
            case ProfileItem.TYPE_DECLARATION:
            case ProfileItem.TYPE_EMAIL:
                showEditDialog(item, position);
                break;

            case ProfileItem.TYPE_GENDER:
                showGenderDialog(item, position);
                break;

            case ProfileItem.TYPE_BIRTHDAY:
                showDatePicker(item, position);
                break;

            case ProfileItem.TYPE_REGION:
                showRegionPicker(item, position);
                break;
        }
    }

    /**
     * 显示文本编辑对话框
     */
    private void showEditDialog(ProfileItem item, int position) {
        EditText editText = new EditText(this);
        editText.setText(item.getValue());
        editText.setSelection(item.getValue().length());
        editText.setPadding(50, 30, 50, 30);

        new AlertDialog.Builder(this)
                .setTitle("编辑" + item.getTitle())
                .setView(editText)
                .setPositiveButton("确定", (dialog, which) -> {
                    String newValue = editText.getText().toString().trim();
                    if (!newValue.isEmpty()) {
                        adapter.updateItem(position, newValue);
                    }
                })
                .setNegativeButton("取消", null)
                .show();
    }

    /**
     * 显示性别选择对话框
     */
    private void showGenderDialog(ProfileItem item, int position) {
        String[] genders = {"男", "女", "直升机","沃尔玛塑料袋"};
        int currentIndex = item.getValue().equals("男") ? 0 :
                item.getValue().equals("女") ? 1 : 2;

        new AlertDialog.Builder(this)
                .setTitle("选择性别")
                .setSingleChoiceItems(genders, currentIndex, (dialog, which) -> {
                    adapter.updateItem(position, genders[which]);
                    dialog.dismiss();
                })
                .setNegativeButton("取消", null)
                .show();
    }

    /**
     * 显示日期选择器
     */
    private void showDatePicker(ProfileItem item, int position) {
        Calendar calendar = Calendar.getInstance();

        // 解析当前日期
        String currentDate = item.getValue();
        if (currentDate != null && !currentDate.isEmpty()) {
            String[] parts = currentDate.split("-");
            if (parts.length == 3) {
                calendar.set(Integer.parseInt(parts[0]),
                        Integer.parseInt(parts[1]) - 1,
                        Integer.parseInt(parts[2]));
            }
        }

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    String date = String.format("%d-%02d-%02d", year, month + 1, dayOfMonth);
                    adapter.updateItem(position, date);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        dialog.show();
    }

    /**
     * 显示地区选择器
     */
    private void showRegionPicker(ProfileItem item, int position) {
        // 简化版地区选择，实际项目建议使用第三方地区选择器
        String[] regions = {
                "长沙市 岳麓区",
                "北京市 朝阳区",
                "上海市 浦东新区",
                "广州市 天河区",
                "深圳市 南山区",
                "杭州市 西湖区"
        };

        new AlertDialog.Builder(this)
                .setTitle("选择地区")
                .setItems(regions, (dialog, which) -> {
                    adapter.updateItem(position, regions[which]);
                })
                .setNegativeButton("取消", null)
                .show();
    }

    /**
     * 更换头像
     */
    private void changeAvatar() {
        String[] options = {"拍照", "从相册选择", "取消"};
        new AlertDialog.Builder(this)
                .setTitle("更换头像")
                .setItems(options, (dialog, which) -> {
                    switch (which) {
                        case 0:
                            // TODO: 打开相机
                            Toast.makeText(this, "打开相机", Toast.LENGTH_SHORT).show();
                            break;
                        case 1:
                            // TODO: 打开相册
                            Toast.makeText(this, "打开相册", Toast.LENGTH_SHORT).show();
                            break;
                        case 2:
                            dialog.dismiss();
                            break;
                    }
                })
                .show();
    }
    /**
     * 保存个人资料
     */
    private void saveProfile() {
        // TODO: 实现保存逻辑（网络请求或本地存储）
        StringBuilder info = new StringBuilder("保存的信息：\n");
        for (ProfileItem item : profileItems) {
            info.append(item.getTitle()).append(": ").append(item.getValue()).append("\n");
        }

        Toast.makeText(this, "保存成功", Toast.LENGTH_SHORT).show();
    }
}
