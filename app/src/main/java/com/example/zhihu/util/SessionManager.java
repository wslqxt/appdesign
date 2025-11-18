package com.example.zhihu.util;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * 用户会话管理
 * 管理用户登录状态
 */
public class SessionManager {
    
    private static final String PREF_NAME = "ZhihuSession";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_REMEMBER = "rememberPassword";
    private static final String KEY_SAVED_PASSWORD = "savedPassword";
    
    private SharedPreferences prefs;
    private SharedPreferences.Editor editor;
    private Context context;
    
    public SessionManager(Context context) {
        this.context = context;
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = prefs.edit();
    }
    
    public void createLoginSession(String username, String email) {
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.putString(KEY_USERNAME, username);
        editor.putString(KEY_EMAIL, email);
        editor.apply();
    }
    
    public void saveCredentials(String username, String password) {
        editor.putBoolean(KEY_REMEMBER, true);
        editor.putString(KEY_USERNAME, username);
        editor.putString(KEY_SAVED_PASSWORD, password);
        editor.apply();
    }
    
    public void clearSavedCredentials() {
        editor.putBoolean(KEY_REMEMBER, false);
        editor.remove(KEY_SAVED_PASSWORD);
        editor.apply();
    }
    
    public boolean isLoggedIn() {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false);
    }
    
    public String getUsername() {
        return prefs.getString(KEY_USERNAME, "");
    }
    
    public String getEmail() {
        return prefs.getString(KEY_EMAIL, "");
    }
    
    public boolean isRememberPassword() {
        return prefs.getBoolean(KEY_REMEMBER, false);
    }
    
    public String getSavedPassword() {
        return prefs.getString(KEY_SAVED_PASSWORD, "");
    }
    
    public void logout() {
        editor.clear();
        editor.apply();
    }
}
