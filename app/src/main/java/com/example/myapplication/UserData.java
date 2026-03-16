package com.example.myapplication;

import java.io.Serializable;

public class UserData implements Serializable {
    private String fullName;
    private String date;
    private String password;
    private String projectName;
    private String comment;

    public UserData(String fullName, String date, String password) {
        this.fullName = fullName;
        this.date = date;
        this.password = password;
    }

    // Геттеры и сеттеры
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
}