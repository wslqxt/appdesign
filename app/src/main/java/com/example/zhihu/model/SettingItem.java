package com.example.zhihu.model;

public class SettingItem {
    private int iconRes;
    private String title;
    private String subtitle;
    private SettingType type;
    private boolean switchState;
    private Class<?> fragmentClass;

    public enum SettingType {
        NORMAL,
        SWITCH,
        HEADER
    }

    // Constructor for normal items
    public SettingItem(int iconRes, String title, Class<?> fragmentClass) {
        this.iconRes = iconRes;
        this.title = title;
        this.type = SettingType.NORMAL;
        this.fragmentClass = fragmentClass;
    }

    // Constructor for switch items
    public SettingItem(int iconRes, String title, boolean switchState) {
        this.iconRes = iconRes;
        this.title = title;
        this.type = SettingType.SWITCH;
        this.switchState = switchState;
    }

    // Constructor for header items
    public SettingItem(String title) {
        this.title = title;
        this.type = SettingType.HEADER;
    }

    public int getIconRes() {
        return iconRes;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public SettingType getType() {
        return type;
    }

    public boolean isSwitchState() {
        return switchState;
    }

    public void setSwitchState(boolean switchState) {
        this.switchState = switchState;
    }

    public Class<?> getFragmentClass() {
        return fragmentClass;
    }
}
