package com.example.classroom.entity;

public class ClassroomDevice {
    private Long id;
    private Long classroomId;
    private Boolean hasBlackboard;
    private Boolean hasMultimedia;
    private Boolean hasDeskChair;
    private Boolean hasProjector;
    private Boolean hasAirConditioner;
    private String deviceDesc;
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getClassroomId() { return classroomId; }
    public void setClassroomId(Long classroomId) { this.classroomId = classroomId; }
    public Boolean getHasBlackboard() { return hasBlackboard; }
    public void setHasBlackboard(Boolean hasBlackboard) { this.hasBlackboard = hasBlackboard; }
    public Boolean getHasMultimedia() { return hasMultimedia; }
    public void setHasMultimedia(Boolean hasMultimedia) { this.hasMultimedia = hasMultimedia; }
    public Boolean getHasDeskChair() { return hasDeskChair; }
    public void setHasDeskChair(Boolean hasDeskChair) { this.hasDeskChair = hasDeskChair; }
    public Boolean getHasProjector() { return hasProjector; }
    public void setHasProjector(Boolean hasProjector) { this.hasProjector = hasProjector; }
    public Boolean getHasAirConditioner() { return hasAirConditioner; }
    public void setHasAirConditioner(Boolean hasAirConditioner) { this.hasAirConditioner = hasAirConditioner; }
    public String getDeviceDesc() { return deviceDesc; }
    public void setDeviceDesc(String deviceDesc) { this.deviceDesc = deviceDesc; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
