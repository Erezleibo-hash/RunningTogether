package com.erez.runningtogether.models;



public class RunType {
    private String typeId;
    private String name;          // לדוגמה: "מרתון", "ספרינט"
    private String distanceRange; // לדוגמה: "42.2 ק״מ", "100-400 מטר"
    private String description;   // הסבר כללי על סוג הריצה
    private String trainingTips;  // טיפים לאימון ותזונה
    private String imageUrl;      // תמונה להמחשה

    public RunType() {
    }

    public RunType(String typeId, String name, String distanceRange, String description, String trainingTips, String imageUrl) {
        this.typeId = typeId;
        this.name = name;
        this.distanceRange = distanceRange;
        this.description = description;
        this.trainingTips = trainingTips;
        this.imageUrl = imageUrl;
    }

    public String getTypeId() { return typeId; }
    public void setTypeId(String typeId) { this.typeId = typeId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDistanceRange() { return distanceRange; }
    public void setDistanceRange(String distanceRange) { this.distanceRange = distanceRange; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTrainingTips() { return trainingTips; }
    public void setTrainingTips(String trainingTips) { this.trainingTips = trainingTips; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    @Override
    public String toString() {
        return "RunType{" +
                "typeId='" + typeId + '\'' +
                ", name='" + name + '\'' +
                ", distanceRange='" + distanceRange + '\'' +
                ", description='" + description + '\'' +
                ", trainingTips='" + trainingTips + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                '}';
    }
}