package com.example.zhihu;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.example.zhihu.R;
import com.example.zhihu.adapter.MainViewPagerAdapter;
import com.example.zhihu.databinding.ActivityMainBinding;
import com.example.zhihu.ui.activity.ProfileActivity;
import com.example.zhihu.ui.fragment.FollowFragment;
import com.example.zhihu.ui.fragment.HotFragment;
import com.example.zhihu.ui.fragment.RecommendFragment;
import com.example.zhihu.ui.fragment.VideoFragment;
import com.example.zhihu.widget.CustomBottomNavigation;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.List;

/**
 * 知乎主界面
 * 包含顶部搜索栏、Tab导航、ViewPager内容区域和底部导航栏
 */
public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding vb;
    private Toolbar toolbar;
    private TabLayout tabLayout;
    private ViewPager2 viewPager;
    private View bottomNavigationView;
    private CustomBottomNavigation bottomNavigation;
    private View fabAdd;

    private MainViewPagerAdapter viewPagerAdapter;
    private List<Fragment> fragmentList;
    private String[] tabTitles = {"关注", "推荐", "热榜", "专栏"};
    private int currentView=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        vb=ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(vb.getRoot());

        initViews();
        setupToolbar();
        setupViewPager();
        setupTabLayout();
        setupBottomNavigation();
        setupFloatingActionButton();
    }

    /**
     * 初始化视图
     */
    private void initViews() {
        toolbar = findViewById(R.id.toolbar);
        tabLayout = findViewById(R.id.tab_layout);
        viewPager = findViewById(R.id.view_pager);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigation = new CustomBottomNavigation();
        fabAdd = findViewById(R.id.fab_add);
    }

    /**
     * 设置工具栏
     */
    private void setupToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }

        // 消息图标点击事件
        findViewById(R.id.iv_message).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: 跳转到消息页面
                // Intent intent = new Intent(MainActivity.this, MessageActivity.class);
                // startActivity(intent);
            }
        });
    }

    /**
     * 设置ViewPager
     */
    private void setupViewPager() {
        fragmentList = new ArrayList<>();
        
        // 添加四个Fragment对应四个Tab
        fragmentList.add(new RecommendFragment());  // 推荐
        fragmentList.add(new FollowFragment());     // 关注
        fragmentList.add(new HotFragment());        // 热榜
        fragmentList.add(new VideoFragment());      // 视频

        viewPagerAdapter = new MainViewPagerAdapter(this, fragmentList);
        viewPager.setAdapter(viewPagerAdapter);
        
        // 设置预加载页面数量
        viewPager.setOffscreenPageLimit(1);

        // ViewPager页面切换监听
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                // 可以在这里处理页面切换的逻辑
            }
        });
    }

    /**
     * 设置TabLayout
     */
    private void setupTabLayout() {
        // 将TabLayout和ViewPager2关联
        new TabLayoutMediator(tabLayout, viewPager, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
                tab.setText(tabTitles[position]);
            }
        }).attach();
    }

    /**
     * 设置底部导航栏
     */
    private void setupBottomNavigation() {
        // 初始化自定义底部导航栏
        bottomNavigation.init(bottomNavigationView);
        
        // 设置导航项选中监听
        bottomNavigation.setOnNavigationItemSelectedListener(new CustomBottomNavigation.OnNavigationItemSelectedListener() {
            @Override
            public void onNavigationItemSelected(int itemId) {
                if (itemId == R.id.nav_home) {
                    // 首页 - 当前页面
                } else if (itemId == R.id.nav_member) {
                    // 统计
                    // TODO: 跳转到统计页面
                    // startActivity(new Intent(MainActivity.this, StatisticsActivity.class));
                } else if (itemId == R.id.nav_explore) {
                    // 创作
                    // TODO: 跳转到创作页面
                    // startActivity(new Intent(MainActivity.this, CreateActivity.class));
                } else if (itemId == R.id.nav_notification) {
                    // 消息
                    // TODO: 跳转到消息页面
                    // startActivity(new Intent(MainActivity.this, MessageActivity.class));
                } else if (itemId == R.id.nav_profile) {
                    // 我的
                    startActivity(new Intent(MainActivity.this, ProfileActivity.class));
                }
            }
        });
    }

    /**
     * 设置悬浮按钮
     */
    private void setupFloatingActionButton() {
        fabAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: 显示发布选项对话框
                showPublishDialog();
            }
        });
    }

    /**
     * 显示发布选项对话框
     */
    private void showPublishDialog() {
        // TODO: 实现发布选项对话框
        // 可以使用BottomSheetDialog或AlertDialog
        // 选项：提问、写文章、写想法等
        
//         示例代码：
         String[] options = {"提问", "写文章", "写想法", "发视频"};
         AlertDialog.Builder builder = new AlertDialog.Builder(this);
         builder.setTitle("发布内容")
                .setItems(options, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        switch (which) {
                            case 0: // 提问
                                break;
                            case 1: // 写文章
                                break;
                            case 2: // 写想法
                                break;
                            case 3: // 发视频
                                break;
                        }
                    }
                })
                .show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // 清理资源
        if (viewPager != null) {
            viewPager.setAdapter(null);
        }
    }
}
