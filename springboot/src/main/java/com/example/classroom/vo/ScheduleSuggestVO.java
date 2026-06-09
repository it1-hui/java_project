package com.example.classroom.vo;

public class ScheduleSuggestVO {
    private Long classroomId;
    private String roomNo;
    private String buildingName;
    private Integer floor;
    private Integer capacity;
    private String deviceText;
    private Integer score;
    private String reason;

    public Long getClassroomId() { return classroomId; }
    public void setClassroomId(Long classroomId) { this.classroomId = classroomId; }
    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }
    public String getBuildingName() { return buildingName; }
    public void setBuildingName(String buildingName) { this.buildingName = buildingName; }
    public Integer getFloor() { return floor; }
    public void setFloor(Integer floor) { this.floor = floor; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public String getDeviceText() { return deviceText; }
    public void setDeviceText(String deviceText) { this.deviceText = deviceText; }
    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
