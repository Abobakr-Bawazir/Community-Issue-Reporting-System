package com.example.communityissuereporting;

public class Admin extends User {

    public Admin() {
        super("admin", "1234");
    }

    @Override
    public boolean authenticate(String username, String password) {
        return this.username.equalsIgnoreCase(username) &&
                this.password.equals(password);
    }
}