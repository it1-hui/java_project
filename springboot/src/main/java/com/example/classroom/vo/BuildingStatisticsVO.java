package com.example.classroom.vo;

public class BuildingStatisticsVO {
    private String buildingName;
    private Integer classroomCount;
    private Integer totalCapacity;

    public String getBuildingName() { return buildingName; }
    public void setBuildingName(String buildingName) { this.buildingName = buildingName; }
    public Integer getClassroomCount() { return classroomCount; }
    public void setClassroomCount(Integer classroomCount) { this.classroomCount = classroomCount; }
    public Integer getTotalCapacity() { return totalCapacity; }
    public void setTotalCapacity(Integer totalCapacity) { this.totalCapacity = totalCapacity; }
}
