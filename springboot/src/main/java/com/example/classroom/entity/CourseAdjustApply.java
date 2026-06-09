package com.example.classroom.entity;

import java.time.LocalDateTime;

public class CourseAdjustApply {
    private Long id;
    private Long scheduleId;
    private String teacherName;
    private Long newClassroomId;
    private String newRoomNo;
    private String newBuildingName;
    private Integer newWeekday;
    private Integer newStartSection;
    private Integer newEndSection;
    private String reason;
    private String status;
    private String auditOpinion;
    private String courseName;
    private String classNo;
    private String oldRoomNo;
    private String oldBuildingName;
    private Integer oldWeekday;
    private Integer oldStartSection;
    private Integer oldEndSection;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getScheduleId() { return scheduleId; }
    public void setScheduleId(Long scheduleId) { this.scheduleId = scheduleId; }
    public String getTeacherName() { return teacherName; }
    public void setTeacherName(String teacherName) { this.teacherName = teacherName; }
    public Long getNewClassroomId() { return newClassroomId; }
    public void setNewClassroomId(Long newClassroomId) { this.newClassroomId = newClassroomId; }
    public String getNewRoomNo() { return newRoomNo; }
    public void setNewRoomNo(String newRoomNo) { this.newRoomNo = newRoomNo; }
    public String getNewBuildingName() { return newBuildingName; }
    public void setNewBuildingName(String newBuildingName) { this.newBuildingName = newBuildingName; }
    public Integer getNewWeekday() { return newWeekday; }
    public void setNewWeekday(Integer newWeekday) { this.newWeekday = newWeekday; }
    public Integer getNewStartSection() { return newStartSection; }
    public void setNewStartSection(Integer newStartSection) { this.newStartSection = newStartSection; }
    public Integer getNewEndSection() { return newEndSection; }
    public void setNewEndSection(Integer newEndSection) { this.newEndSection = newEndSection; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getAuditOpinion() { return auditOpinion; }
    public void setAuditOpinion(String auditOpinion) { this.auditOpinion = auditOpinion; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public String getClassNo() { return classNo; }
    public void setClassNo(String classNo) { this.classNo = classNo; }
    public String getOldRoomNo() { return oldRoomNo; }
    public void setOldRoomNo(String oldRoomNo) { this.oldRoomNo = oldRoomNo; }
    public String getOldBuildingName() { return oldBuildingName; }
    public void setOldBuildingName(String oldBuildingName) { this.oldBuildingName = oldBuildingName; }
    public Integer getOldWeekday() { return oldWeekday; }
    public void setOldWeekday(Integer oldWeekday) { this.oldWeekday = oldWeekday; }
    public Integer getOldStartSection() { return oldStartSection; }
    public void setOldStartSection(Integer oldStartSection) { this.oldStartSection = oldStartSection; }
    public Integer getOldEndSection() { return oldEndSection; }
    public void setOldEndSection(Integer oldEndSection) { this.oldEndSection = oldEndSection; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
}
