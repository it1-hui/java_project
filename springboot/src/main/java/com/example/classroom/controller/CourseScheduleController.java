package com.example.classroom.controller;

import com.example.classroom.common.Result;
import com.example.classroom.dto.CourseScheduleQueryDTO;
import com.example.classroom.dto.ScheduleSuggestDTO;
import com.example.classroom.entity.CourseSchedule;
import com.example.classroom.service.CourseScheduleService;
import com.example.classroom.vo.ScheduleSuggestVO;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/schedules")
public class CourseScheduleController {
    private final CourseScheduleService scheduleService;

    public CourseScheduleController(CourseScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @GetMapping
    public Result<List<CourseSchedule>> list(CourseScheduleQueryDTO query) {
        return Result.success(scheduleService.list(query));
    }

    @GetMapping("/{id}")
    public Result<CourseSchedule> detail(@PathVariable Long id) {
        return Result.success(scheduleService.detail(id));
    }

    @PostMapping
    public Result<Void> save(@RequestBody CourseSchedule schedule) {
        scheduleService.save(schedule);
        return Result.success();
    }

    @PutMapping
    public Result<Void> update(@RequestBody CourseSchedule schedule) {
        scheduleService.update(schedule);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        scheduleService.delete(id);
        return Result.success();
    }

    @PostMapping("/suggest")
    public Result<List<ScheduleSuggestVO>> suggest(@Validated @RequestBody ScheduleSuggestDTO dto) {
        return Result.success(scheduleService.suggest(dto));
    }

    @GetMapping("/teacher")
    public Result<List<CourseSchedule>> teacherCourses(@RequestParam String teacherName,
                                                       @RequestParam(required = false) String semester) {
        return Result.success(scheduleService.teacherCourses(teacherName, semester));
    }
}
