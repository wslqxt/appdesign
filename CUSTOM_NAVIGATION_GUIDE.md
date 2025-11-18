# 自定义底部导航栏使用说明

## 概述
已将 Material Design 的 `BottomNavigationView` 和 `FloatingActionButton` 替换为自定义实现。

## 文件结构

### 布局文件
1. **custom_bottom_navigation.xml** - 自定义底部导航栏布局
   - 包含5个导航项：首页、统计、创作、消息、我的
   - 每个导航项包含图标和文本
   - 使用 LinearLayout 实现等宽分布

### Drawable 资源
1. **fab_bg.xml** - 悬浮按钮背景（圆形）
2. **fab_ripple.xml** - 悬浮按钮点击涟漪效果
3. **nav_item_selected.xml** - 导航项选中状态颜色选择器

### Java 类
1. **CustomBottomNavigation.java** - 底部导航栏管理类
   - 管理导航项的选中状态
   - 处理点击事件
   - 提供监听接口

## 使用方法

### 1. 在布局中引入
```xml
<include
    layout="@layout/custom_bottom_navigation"
    android:layout_width="match_parent"
    android:layout_height="70dp" />
```

### 2. 在 Activity 中初始化
```java
// 获取底部导航栏视图
View bottomNavigationView = findViewById(R.id.bottom_navigation);

// 创建管理器
CustomBottomNavigation bottomNavigation = new CustomBottomNavigation();

// 初始化（会自动设置点击监听和默认选中首页）
bottomNavigation.init(bottomNavigationView);

// 设置导航项选中监听
bottomNavigation.setOnNavigationItemSelectedListener(new CustomBottomNavigation.OnNavigationItemSelectedListener() {
    @Override
    public void onNavigationItemSelected(int itemId) {
        if (itemId == R.id.nav_home) {
            // 处理首页点击
        } else if (itemId == R.id.nav_member) {
            // 处理统计点击
        } else if (itemId == R.id.nav_explore) {
            // 处理创作点击
        } else if (itemId == R.id.nav_notification) {
            // 处理消息点击
        } else if (itemId == R.id.nav_profile) {
            // 处理我的点击
        }
    }
});
```

### 3. 悬浮按钮使用
```xml
<!-- 自定义悬浮按钮 -->
<FrameLayout
    android:id="@+id/fab_add"
    android:layout_width="56dp"
    android:layout_height="56dp"
    android:background="@drawable/fab_ripple"
    android:elevation="6dp"
    android:clickable="true"
    android:focusable="true">

    <ImageView
        android:layout_width="24dp"
        android:layout_height="24dp"
        android:layout_gravity="center"
        android:src="@android:drawable/ic_input_add"
        android:tint="@android:color/white" />
</FrameLayout>
```

```java
View fabAdd = findViewById(R.id.fab_add);
fabAdd.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        // 处理悬浮按钮点击
    }
});
```

## 自定义选项

### 修改选中颜色
在 `CustomBottomNavigation.java` 中修改：
```java
private int selectedColor = 0xFF0084FF; // 选中颜色（蓝色）
private int unselectedColor = 0xFF999999; // 未选中颜色（灰色）
```

### 修改导航项图标
在 `custom_bottom_navigation.xml` 中修改每个 ImageView 的 `android:src` 属性：
```xml
<ImageView
    android:id="@+id/nav_home_icon"
    android:src="@drawable/your_icon" />
```

### 修改导航项文本
在 `custom_bottom_navigation.xml` 中修改每个 TextView 的 `android:text` 属性。

## 优势
1. **完全自定义** - 不依赖 Material Design 库
2. **灵活控制** - 可以自由修改样式和行为
3. **性能优化** - 减少库依赖，减小 APK 体积
4. **易于扩展** - 可以轻松添加新功能（如徽章、动画等）

## 注意事项
1. 确保所有图标资源存在于 `res/drawable` 目录
2. 导航项 ID 必须与代码中的 ID 匹配
3. 如需添加动画效果，可在 `CustomBottomNavigation` 类中扩展
