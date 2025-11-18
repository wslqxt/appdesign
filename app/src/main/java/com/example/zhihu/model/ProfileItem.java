package com.example.zhihu.model;

/**
 * 个人资料项数据模型
 */
public class ProfileItem {
    private int iconResId;      // 图标资源ID
    private String title;       // 标题
    private String value;       // 当前值
    private int type;          // 项目类型

    // 类型常量
    public static final int TYPE_TEXT = 0;      // 文本类型
    public static final int TYPE_PHONE = 1;     // 手机号
    public static final int TYPE_EMAIL = 2;     // 邮箱
    public static final int TYPE_GENDER = 3;    // 性别
    public static final int TYPE_BIRTHDAY = 4;  // 生日
    public static final int TYPE_REGION = 5;    // 地区
    public static final int TYPE_DECLARATION=6;//名言警句
    public ProfileItem(int iconResId, String title, String value, int type) {
        this.iconResId = iconResId;
        this.title = title;
        this.value = value;
        this.type = type;
    }

    public int getIconResId() {
        return iconResId;
    }

    public void setIconResId(int iconResId) {
        this.iconResId = iconResId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
}
