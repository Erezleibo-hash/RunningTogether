package com.erez.runningtogether.models;


public class WorkoutLog {
    private String logId;
    private String userId;
    private String runTypeName;
    private double distanceKm;      // מרחק בקילומטרים
    private long durationSeconds;   // משך הריצה בשניות
    private long timestamp;         // תאריך ושעת האימון (Milliseconds)

    public WorkoutLog() {
    }

    public WorkoutLog(String logId, String userId, String runTypeName, double distanceKm, long durationSeconds, long timestamp) {
        this.logId = logId;
        this.userId = userId;
        this.runTypeName = runTypeName;
        this.distanceKm = distanceKm;
        this.durationSeconds = durationSeconds;
        this.timestamp = timestamp;
    }

    // חישוב קצב ממוצע (דקות לקילומטר)
    public double calculatePaceMinPerKm() {
        if (distanceKm <= 0) return 0;
        double totalMinutes = durationSeconds / 60.0;
        return totalMinutes / distanceKm;
    }

    @Override
    public String toString() {
        return "WorkoutLog{" +
                "logId='" + logId + '\'' +
                ", userId='" + userId + '\'' +
                ", runTypeName='" + runTypeName + '\'' +
                ", distanceKm=" + distanceKm +
                ", durationSeconds=" + durationSeconds +
                ", timestamp=" + timestamp +
                '}';
    }

    public String getLogId() { return logId; }
    public void setLogId(String logId) { this.logId = logId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getRunTypeName() { return runTypeName; }
    public void setRunTypeName(String runTypeName) { this.runTypeName = runTypeName; }

    public double getDistanceKm() { return distanceKm; }
    public void setDistanceKm(double distanceKm) { this.distanceKm = distanceKm; }

    public long getDurationSeconds() { return durationSeconds; }
    public void setDurationSeconds(long durationSeconds) { this.durationSeconds = durationSeconds; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}
