# 知乎风格 Android 布局文件

这是一套模仿知乎App的Android布局文件集合，适用于Android Studio开发。

## 📁 文件说明

### 主要布局文件

1. **activity_main.xml** - 主界面布局
   - 顶部搜索栏和消息图标
   - Tab标签栏（推荐、关注、热榜、视频）
   - ViewPager2内容区域
   - 底部导航栏
   - 悬浮添加按钮

2. **item_question_card.xml** - 问答卡片布局
   - 用户信息栏（头像、用户名、简介）
   - 关注按钮
   - 问题标题
   - 回答内容
   - 回答配图（可选）
   - 互动栏（赞同、评论、收藏、分享）

3. **fragment_recommend.xml** - 推荐页面Fragment
   - RecyclerView显示问答列表
   - 下拉刷新功能

4. **activity_question_detail.xml** - 问题详情页
   - 可折叠的问题标题区域
   - 关注数和回答数统计
   - Tab切换（全部回答、等你来答）
   - 回答列表
   - 底部操作栏

5. **item_hot_list.xml** - 热榜列表项
   - 排名显示
   - 标题和热度
   - 缩略图

6. **activity_profile.xml** - 个人主页
   - 用户信息头部
   - 统计数据（关注、粉丝、获赞）
   - Tab栏（动态、回答、文章、专栏）

### 资源文件

- **menu/bottom_nav_menu.xml** - 底部导航菜单配置
- **color/bottom_nav_color.xml** - 底部导航颜色状态选择器
- **drawable/bg_follow_button.xml** - 关注按钮背景
- **drawable/bg_comment_input.xml** - 评论输入框背景

## 🎨 设计特点

- **知乎蓝色主题**: #0084FF
- **Material Design**: 使用Material组件库
- **卡片式布局**: 清晰的内容分隔
- **响应式设计**: 支持不同屏幕尺寸

## 📦 依赖库

需要在 `build.gradle` 中添加以下依赖：

```gradle
dependencies {
    // Material Design
    implementation 'com.google.android.material:material:1.9.0'
    
    // AndroidX
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
    implementation 'androidx.recyclerview:recyclerview:1.3.1'
    implementation 'androidx.viewpager2:viewpager2:1.0.0'
    implementation 'androidx.cardview:cardview:1.0.0'
    implementation 'androidx.swiperefreshlayout:swiperefreshlayout:1.1.0'
    
    // 圆形头像 (可选)
    implementation 'de.hdodenhof:circleimageview:3.1.0'
}
```

## 🖼️ 需要的图标资源

在 `res/drawable/` 目录下需要添加以下图标（可以使用Vector Asset或PNG）：

- `ic_home.xml` - 首页图标
- `ic_people.xml` - 会员图标
- `ic_explore.xml` - 发现图标
- `ic_notifications.xml` - 消息图标
- `ic_person.xml` - 我的图标
- `ic_thumb_up.xml` - 点赞图标
- `ic_comment.xml` - 评论图标
- `ic_star.xml` - 收藏图标
- `ic_share.xml` - 分享图标
- `ic_back.xml` - 返回图标
- `ic_edit.xml` - 编辑图标
- `ic_person_add.xml` - 邀请图标
- `ic_settings.xml` - 设置图标
- `ic_default_avatar.xml` - 默认头像

## 🚀 使用说明

1. 将所有XML文件复制到对应的 `res/` 目录下
2. 在 `build.gradle` 中添加必要的依赖
3. 准备所需的图标资源
4. 在Activity/Fragment中引用这些布局文件
5. 根据实际需求调整颜色、尺寸等参数

## 📝 注意事项

- 部分布局使用了第三方库（如CircleImageView），请确保已添加依赖
- 图标资源需要自行准备或使用系统默认图标
- 布局文件中的tools命名空间仅用于预览，不影响运行时效果
- 建议根据实际项目需求调整布局参数

## 🎯 适用场景

- 问答社区类App
- 知识分享平台
- 社交类应用
- 内容推荐类应用

---

**开发环境**: Android Studio
**最低SDK版本**: API 21 (Android 5.0)
**目标SDK版本**: API 33+
