package com.example.classroom.service;

import com.example.classroom.vo.BuildingStatisticsVO;
import com.example.classroom.vo.DeviceStatisticsVO;
import com.example.classroom.vo.StatisticsOverviewVO;
import com.example.classroom.vo.UtilizationVO;
import java.util.List;

public interface StatisticsService {
    StatisticsOverviewVO overview();
    List<BuildingStatisticsVO> building();
    DeviceStatisticsVO device();
    List<UtilizationVO> utilization(String semester);
}
