package com.example.zhihu.model;

public class Account {
    private String username;
    private String email;
    private boolean isCurrent;

    public Account(String username, String email, boolean isCurrent) {
        this.username = username;
        this.email = email;
        this.isCurrent = isCurrent;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public boolean isCurrent() {
        return isCurrent;
    }

    public void setCurrent(boolean current) {
        isCurrent = current;
    }
}
