package com.example.SpringSecurityDemo.security;

public class loginRequest {

    String username;
    String password;

    public loginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public loginRequest(){

    }
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        password = password;
    }


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
