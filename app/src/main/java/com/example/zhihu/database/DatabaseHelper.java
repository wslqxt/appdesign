package com.example.zhihu.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.zhihu.model.Account;

import java.util.ArrayList;
import java.util.List;

/**
 * 数据库帮助类
 * 管理用户账户数据
 */
public class DatabaseHelper extends SQLiteOpenHelper {
    
    private static final String DATABASE_NAME = "zhihu_account.db";
    private static final int DATABASE_VERSION = 1;
    
    // 创建用户表的SQL语句
    private static final String CREATE_ACCOUNT_TABLE = 
            "CREATE TABLE IF NOT EXISTS account_data (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "account TEXT NOT NULL UNIQUE," +
            "email TEXT NOT NULL," +
            "password TEXT NOT NULL," +
            "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";
    
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_ACCOUNT_TABLE);
    }
    
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS account_data");
        onCreate(db);
    }
    
    /**
     * 删除账号
     * @param account 账号名
     * @return 是否删除成功
     */
    public boolean deleteAccount(String account) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsDeleted = db.delete("account_data", "account = ?", new String[]{account});
        db.close();
        return rowsDeleted > 0;
    }
    
    /**
     * 获取所有账号列表
     * @param currentUsername 当前登录的用户名
     * @return 账号列表
     */
    public List<Account> getAllAccounts(String currentUsername) {
        List<Account> accounts = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        
        Cursor cursor = db.query("account_data", 
                new String[]{"account", "email"}, 
                null, null, null, null, "created_at DESC");
        
        if (cursor.moveToFirst()) {
            do {
                String username = cursor.getString(0);
                String email = cursor.getString(1);
                boolean isCurrent = username.equals(currentUsername);
                accounts.add(new Account(username, email, isCurrent));
            } while (cursor.moveToNext());
        }
        
        cursor.close();
        db.close();
        return accounts;
    }
}
