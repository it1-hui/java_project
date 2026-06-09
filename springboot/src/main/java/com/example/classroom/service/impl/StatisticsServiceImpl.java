package com.example.classroom.service.impl;

import com.example.classroom.mapper.ClassroomMapper;
import com.example.classroom.mapper.CourseScheduleMapper;
import com.example.classroom.mapper.ReservationMapper;
import com.example.classroom.service.StatisticsService;
import com.example.classroom.vo.BuildingStatisticsVO;
import com.example.classroom.vo.DeviceStatisticsVO;
import com.example.classroom.vo.StatisticsOverviewVO;
import com.example.classroom.vo.UtilizationVO;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StatisticsServiceImpl implements StatisticsService {
    private final ClassroomMapper classroomMapper;
    private final CourseScheduleMapper scheduleMapper;
    private final ReservationMapper reservationMapper;

    public StatisticsServiceImpl(ClassroomMapper classroomMapper, CourseScheduleMapper scheduleMapper, ReservationMapper reservationMapper) {
        this.classroomMapper = classroomMapper;
        this.scheduleMapper = scheduleMapper;
        this.reservationMapper = reservationMapper;
    }

    @Override
    public StatisticsOverviewVO overview() {
        StatisticsOverviewVO vo = classroomMapper.selectOverview();
        vo.setTotalCourse(scheduleMapper.countCourse());
        vo.setTotalReservation(reservationMapper.countReservation());
        return vo;
    }

    @Override
    public List<BuildingStatisticsVO> building() {
        return classroomMapper.selectBuildingStatistics();
    }

    @Override
    public DeviceStatisticsVO device() {
        return classroomMapper.selectDeviceStatistics();
    }

    @Override
    public List<UtilizationVO> utilization(String semester) {
        return scheduleMapper.selectUtilization(semester, 40);
    }
}
