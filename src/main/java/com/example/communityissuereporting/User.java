package com.example.communityissuereporting;

public abstract class User {

    protected String username;
    protected String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public abstract boolean authenticate(String username, String password);

    public String getUsername() {
        return username;
    }
}