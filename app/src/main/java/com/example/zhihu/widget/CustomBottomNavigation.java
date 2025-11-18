package com.example.zhihu.widget;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.LinearLayout;

/**
 * 自定义底部导航栏帮助类
 * 管理导航项的选中状态和点击事件
 */
public class CustomBottomNavigation {
    
    private LinearLayout navHome, navMember, navExplore, navNotification, navProfile;
    private TextView textHome, textMember, textExplore, textNotification, textProfile;
    
    private int selectedColor = 0xFF0084FF; // 选中文本颜色：蓝色
    private int unselectedColor = 0xFF999999; // 未选中文本颜色：灰色
    
    private int currentSelectedId = -1;
    private OnNavigationItemSelectedListener listener;
    
    /**
     * 初始化底部导航栏
     */
    public void init(View bottomNavView) {
        // 获取所有导航项
        navHome = bottomNavView.findViewById(com.example.zhihu.R.id.nav_home);
        navMember = bottomNavView.findViewById(com.example.zhihu.R.id.nav_member);
        navExplore = bottomNavView.findViewById(com.example.zhihu.R.id.nav_explore);
        navNotification = bottomNavView.findViewById(com.example.zhihu.R.id.nav_notification);
        navProfile = bottomNavView.findViewById(com.example.zhihu.R.id.nav_profile);
        
        // 获取所有文本
        textHome = bottomNavView.findViewById(com.example.zhihu.R.id.nav_home_text);
        textMember = bottomNavView.findViewById(com.example.zhihu.R.id.nav_member_text);
        textExplore = bottomNavView.findViewById(com.example.zhihu.R.id.nav_explore_text);
        textNotification = bottomNavView.findViewById(com.example.zhihu.R.id.nav_notification_text);
        textProfile = bottomNavView.findViewById(com.example.zhihu.R.id.nav_profile_text);
        
        // 设置点击监听
        setupClickListeners();
        
        // 默认选中首页
        setSelectedItem(com.example.zhihu.R.id.nav_home);
    }
    
    /**
     * 设置点击监听器
     */
    private void setupClickListeners() {
        View.OnClickListener clickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int id = v.getId();
                if (id != currentSelectedId) {
                    setSelectedItem(id);
                    if (listener != null) {
                        listener.onNavigationItemSelected(id);
                    }
                }
            }
        };
        
        navHome.setOnClickListener(clickListener);
        navMember.setOnClickListener(clickListener);
        navExplore.setOnClickListener(clickListener);
        navNotification.setOnClickListener(clickListener);
        navProfile.setOnClickListener(clickListener);
    }
    
    /**
     * 设置选中项
     */
    public void setSelectedItem(int itemId) {
        // 取消之前的选中状态
        resetAllItems();
        
        // 设置新的选中状态
        currentSelectedId = itemId;
        
        if (itemId == com.example.zhihu.R.id.nav_home) {
            setItemSelected(textHome);
        } else if (itemId == com.example.zhihu.R.id.nav_member) {
            setItemSelected(textMember);
        } else if (itemId == com.example.zhihu.R.id.nav_explore) {
            setItemSelected(textExplore);
        } else if (itemId == com.example.zhihu.R.id.nav_notification) {
            setItemSelected(textNotification);
        } else if (itemId == com.example.zhihu.R.id.nav_profile) {
            setItemSelected(textProfile);
        }
    }
    
    /**
     * 重置所有导航项为未选中状态
     */
    private void resetAllItems() {
        setItemUnselected(textHome);
        setItemUnselected(textMember);
        setItemUnselected(textExplore);
        setItemUnselected(textNotification);
        setItemUnselected(textProfile);
    }
    
    /**
     * 设置某个导航项为选中状态
     */
    private void setItemSelected(TextView text) {
        text.setTextColor(selectedColor);
    }
    
    /**
     * 设置某个导航项为未选中状态
     */
    private void setItemUnselected(TextView text) {
        text.setTextColor(unselectedColor);
    }
    
    /**
     * 设置导航项选中监听器
     */
    public void setOnNavigationItemSelectedListener(OnNavigationItemSelectedListener listener) {
        this.listener = listener;
    }
    
    /**
     * 获取当前选中项的ID
     */
    public int getCurrentSelectedId() {
        return currentSelectedId;
    }
    
    /**
     * 导航项选中监听接口
     */
    public interface OnNavigationItemSelectedListener {
        void onNavigationItemSelected(int itemId);
    }
}
