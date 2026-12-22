package com.erez.runningtogether.models;


import java.util.ArrayList;
import java.util.List;

public class User {
    private String userId;
    private String fname;
    private String lname;
    private String phone;
    private String password;
    private String email;
    private int age;
    private String fitnessLevel; // מתחיל, בינוני, מתקדם
    private String profileImageUrl;
    private List<String> joinedGroupIds; // רשימת מזהי הקבוצות שהמשתמש הצטרף אליהן

    // בנאי ריק - חובה עבור Firebase
    public User() {
        this.joinedGroupIds = new ArrayList<>();
    }

    public User(String userId, String fname, String lname, String phone, String password, String email, int age, String fitnessLevel, String profileImageUrl, List<String> joinedGroupIds) {
        this.userId = userId;
        this.fname = fname;
        this.lname = lname;
        this.phone = phone;
        this.password = password;
        this.email = email;
        this.age = age;
        this.fitnessLevel = fitnessLevel;
        this.profileImageUrl = profileImageUrl;
        this.joinedGroupIds = joinedGroupIds;
    }


    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }



    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getFitnessLevel() { return fitnessLevel; }
    public void setFitnessLevel(String fitnessLevel) { this.fitnessLevel = fitnessLevel; }

    public String getProfileImageUrl() { return profileImageUrl; }
    public void setProfileImageUrl(String profileImageUrl) { this.profileImageUrl = profileImageUrl; }

    public List<String> getJoinedGroupIds() { return joinedGroupIds; }
    public void setJoinedGroupIds(List<String> joinedGroupIds) { this.joinedGroupIds = joinedGroupIds; }


    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", fname='" + fname + '\'' +
                ", lname='" + lname + '\'' +
                ", phone='" + phone + '\'' +
                ", password='" + password + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", fitnessLevel='" + fitnessLevel + '\'' +
                ", profileImageUrl='" + profileImageUrl + '\'' +
                ", joinedGroupIds=" + joinedGroupIds +
                '}';
    }
}