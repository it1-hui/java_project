package com.example.classroom.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ScheduleSuggestDTO {
    @NotBlank(message = "学期不能为空")
    private String semester;
    @NotNull(message = "星期不能为空")
    private Integer weekday;
    @NotNull(message = "开始节次不能为空")
    private Integer startSection;
    @NotNull(message = "结束节次不能为空")
    private Integer endSection;
    @NotNull(message = "上课人数不能为空")
    private Integer studentCount;
    private Boolean needBlackboard;
    private Boolean needMultimedia;
    private Boolean needProjector;
    private Boolean needAirConditioner;
    private String buildingName;

    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }
    public Integer getWeekday() { return weekday; }
    public void setWeekday(Integer weekday) { this.weekday = weekday; }
    public Integer getStartSection() { return startSection; }
    public void setStartSection(Integer startSection) { this.startSection = startSection; }
    public Integer getEndSection() { return endSection; }
    public void setEndSection(Integer endSection) { this.endSection = endSection; }
    public Integer getStudentCount() { return studentCount; }
    public void setStudentCount(Integer studentCount) { this.studentCount = studentCount; }
    public Boolean getNeedBlackboard() { return needBlackboard; }
    public void setNeedBlackboard(Boolean needBlackboard) { this.needBlackboard = needBlackboard; }
    public Boolean getNeedMultimedia() { return needMultimedia; }
    public void setNeedMultimedia(Boolean needMultimedia) { this.needMultimedia = needMultimedia; }
    public Boolean getNeedProjector() { return needProjector; }
    public void setNeedProjector(Boolean needProjector) { this.needProjector = needProjector; }
    public Boolean getNeedAirConditioner() { return needAirConditioner; }
    public void setNeedAirConditioner(Boolean needAirConditioner) { this.needAirConditioner = needAirConditioner; }
    public String getBuildingName() { return buildingName; }
    public void setBuildingName(String buildingName) { this.buildingName = buildingName; }
}
