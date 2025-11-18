package com.example.zhihu.model;

/**
 * 用户数据模型
 */
public class User {
    private int id;
    private String account;
    private String email;
    private String password;
    
    public User() {
    }
    
    public User(String account, String email, String password) {
        this.account = account;
        this.email = email;
        this.password = password;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getAccount() {
        return account;
    }
    
    public void setAccount(String account) {
        this.account = account;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
}
