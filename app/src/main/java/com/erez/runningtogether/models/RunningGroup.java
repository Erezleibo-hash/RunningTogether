package com.erez.runningtogether.models;


import java.util.ArrayList;
import java.util.List;

public class RunningGroup {
    private String groupId;
    private String groupName;
    private String runTypeName;     // סוג הריצה של הקבוצה (למשל: חצי מרתון)
    private String city;            // עיר / אזור פעילות
    private String meetingPoint;    // נקודת מפגש מדויקת
    private double latitude;        // קו רוחב למפה (GPS)
    private double longitude;       // קו אורך למפה (GPS)
    private String schedule;        // מועדי אימון (למשל: "ימי ראשון ורביעי ב-19:00")
    private String difficultyLevel; // רמת קושי
    private String creatorId;       // מזהה המשתמש שיצר את הקבוצה
    private int maxMembers;         // מספר משתתפים מקסימלי
    private List<String> memberIds; // רשימת מזהי המשתתפים בקבוצה

    public RunningGroup() {
        this.memberIds = new ArrayList<>();
    }

    public RunningGroup(String groupId, String groupName, String runTypeName, String city,
                        String meetingPoint, double latitude, double longitude,
                        String schedule, String difficultyLevel, String creatorId, int maxMembers) {
        this.groupId = groupId;
        this.groupName = groupName;
        this.runTypeName = runTypeName;
        this.city = city;
        this.meetingPoint = meetingPoint;
        this.latitude = latitude;
        this.longitude = longitude;
        this.schedule = schedule;
        this.difficultyLevel = difficultyLevel;
        this.creatorId = creatorId;
        this.maxMembers = maxMembers;
        this.memberIds = new ArrayList<>();
        this.memberIds.add(creatorId); // יוצר הקבוצה מצורף אוטומטית
    }

    // מתודת עזר לבדיקה האם הקבוצה מלאה
    public boolean isFull() {
        return memberIds != null && memberIds.size() >= maxMembers;
    }

    public String getGroupId() { return groupId; }
    public void setGroupId(String groupId) { this.groupId = groupId; }

    public String getGroupName() { return groupName; }
    public void setGroupName(String groupName) { this.groupName = groupName; }

    public String getRunTypeName() { return runTypeName; }
    public void setRunTypeName(String runTypeName) { this.runTypeName = runTypeName; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getMeetingPoint() { return meetingPoint; }
    public void setMeetingPoint(String meetingPoint) { this.meetingPoint = meetingPoint; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public String getSchedule() { return schedule; }
    public void setSchedule(String schedule) { this.schedule = schedule; }

    public String getDifficultyLevel() { return difficultyLevel; }
    public void setDifficultyLevel(String difficultyLevel) { this.difficultyLevel = difficultyLevel; }

    public String getCreatorId() { return creatorId; }
    public void setCreatorId(String creatorId) { this.creatorId = creatorId; }

    public int getMaxMembers() { return maxMembers; }
    public void setMaxMembers(int maxMembers) { this.maxMembers = maxMembers; }

    public List<String> getMemberIds() { return memberIds; }
    public void setMemberIds(List<String> memberIds) { this.memberIds = memberIds; }

    @Override
    public String toString() {
        return "RunningGroup{" +
                "groupId='" + groupId + '\'' +
                ", groupName='" + groupName + '\'' +
                ", runTypeName='" + runTypeName + '\'' +
                ", city='" + city + '\'' +
                ", meetingPoint='" + meetingPoint + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                ", schedule='" + schedule + '\'' +
                ", difficultyLevel='" + difficultyLevel + '\'' +
                ", creatorId='" + creatorId + '\'' +
                ", maxMembers=" + maxMembers +
                ", memberIds=" + memberIds +
                '}';
    }
}
