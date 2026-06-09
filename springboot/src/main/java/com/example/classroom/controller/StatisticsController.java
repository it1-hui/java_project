package com.example.classroom.controller;

import com.example.classroom.common.Result;
import com.example.classroom.service.StatisticsService;
import com.example.classroom.vo.BuildingStatisticsVO;
import com.example.classroom.vo.DeviceStatisticsVO;
import com.example.classroom.vo.StatisticsOverviewVO;
import com.example.classroom.vo.UtilizationVO;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/statistics")
public class StatisticsController {
    private final StatisticsService statisticsService;

    public StatisticsController(StatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }

    @GetMapping("/overview")
    public Result<StatisticsOverviewVO> overview() {
        return Result.success(statisticsService.overview());
    }

    @GetMapping("/building")
    public Result<List<BuildingStatisticsVO>> building() {
        return Result.success(statisticsService.building());
    }

    @GetMapping("/device")
    public Result<DeviceStatisticsVO> device() {
        return Result.success(statisticsService.device());
    }

    @GetMapping("/utilization")
    public Result<List<UtilizationVO>> utilization(@RequestParam(defaultValue = "2025-2026-1") String semester) {
        return Result.success(statisticsService.utilization(semester));
    }
}
