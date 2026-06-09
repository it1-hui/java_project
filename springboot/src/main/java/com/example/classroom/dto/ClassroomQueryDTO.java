package com.example.classroom.dto;

public class ClassroomQueryDTO {
    private String roomNo;
    private String buildingName;
    private Integer floor;
    private Integer minCapacity;
    private Integer maxCapacity;
    private String status;
    private Boolean needBlackboard;
    private Boolean needMultimedia;
    private Boolean needProjector;
    private Boolean needAirConditioner;

    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }
    public String getBuildingName() { return buildingName; }
    public void setBuildingName(String buildingName) { this.buildingName = buildingName; }
    public Integer getFloor() { return floor; }
    public void setFloor(Integer floor) { this.floor = floor; }
    public Integer getMinCapacity() { return minCapacity; }
    public void setMinCapacity(Integer minCapacity) { this.minCapacity = minCapacity; }
    public Integer getMaxCapacity() { return maxCapacity; }
    public void setMaxCapacity(Integer maxCapacity) { this.maxCapacity = maxCapacity; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Boolean getNeedBlackboard() { return needBlackboard; }
    public void setNeedBlackboard(Boolean needBlackboard) { this.needBlackboard = needBlackboard; }
    public Boolean getNeedMultimedia() { return needMultimedia; }
    public void setNeedMultimedia(Boolean needMultimedia) { this.needMultimedia = needMultimedia; }
    public Boolean getNeedProjector() { return needProjector; }
    public void setNeedProjector(Boolean needProjector) { this.needProjector = needProjector; }
    public Boolean getNeedAirConditioner() { return needAirConditioner; }
    public void setNeedAirConditioner(Boolean needAirConditioner) { this.needAirConditioner = needAirConditioner; }
}
