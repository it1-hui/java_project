package com.example.classroom.vo;

public class UtilizationVO {
    private Long classroomId;
    private String roomNo;
    private String buildingName;
    private Integer capacity;
    private Integer usedSections;
    private Integer totalSections;
    private Double utilizationRate;

    public Long getClassroomId() { return classroomId; }
    public void setClassroomId(Long classroomId) { this.classroomId = classroomId; }
    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }
    public String getBuildingName() { return buildingName; }
    public void setBuildingName(String buildingName) { this.buildingName = buildingName; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public Integer getUsedSections() { return usedSections; }
    public void setUsedSections(Integer usedSections) { this.usedSections = usedSections; }
    public Integer getTotalSections() { return totalSections; }
    public void setTotalSections(Integer totalSections) { this.totalSections = totalSections; }
    public Double getUtilizationRate() { return utilizationRate; }
    public void setUtilizationRate(Double utilizationRate) { this.utilizationRate = utilizationRate; }
}
