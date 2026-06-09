package com.example.classroom.vo;

public class StatisticsOverviewVO {
    private Integer totalClassroom;
    private Integer availableClassroom;
    private Integer repairClassroom;
    private Integer disabledClassroom;
    private Integer totalSeat;
    private Double avgSeat;
    private Integer totalCourse;
    private Integer totalReservation;

    public Integer getTotalClassroom() { return totalClassroom; }
    public void setTotalClassroom(Integer totalClassroom) { this.totalClassroom = totalClassroom; }
    public Integer getAvailableClassroom() { return availableClassroom; }
    public void setAvailableClassroom(Integer availableClassroom) { this.availableClassroom = availableClassroom; }
    public Integer getRepairClassroom() { return repairClassroom; }
    public void setRepairClassroom(Integer repairClassroom) { this.repairClassroom = repairClassroom; }
    public Integer getDisabledClassroom() { return disabledClassroom; }
    public void setDisabledClassroom(Integer disabledClassroom) { this.disabledClassroom = disabledClassroom; }
    public Integer getTotalSeat() { return totalSeat; }
    public void setTotalSeat(Integer totalSeat) { this.totalSeat = totalSeat; }
    public Double getAvgSeat() { return avgSeat; }
    public void setAvgSeat(Double avgSeat) { this.avgSeat = avgSeat; }
    public Integer getTotalCourse() { return totalCourse; }
    public void setTotalCourse(Integer totalCourse) { this.totalCourse = totalCourse; }
    public Integer getTotalReservation() { return totalReservation; }
    public void setTotalReservation(Integer totalReservation) { this.totalReservation = totalReservation; }
}
