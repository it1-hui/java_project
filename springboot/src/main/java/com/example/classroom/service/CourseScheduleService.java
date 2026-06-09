package com.example.classroom.service;

import com.example.classroom.dto.CourseScheduleQueryDTO;
import com.example.classroom.dto.ScheduleSuggestDTO;
import com.example.classroom.entity.CourseSchedule;
import com.example.classroom.vo.ScheduleSuggestVO;
import java.util.List;

public interface CourseScheduleService {
    List<CourseSchedule> list(CourseScheduleQueryDTO query);
    CourseSchedule detail(Long id);
    void save(CourseSchedule schedule);
    void update(CourseSchedule schedule);
    void delete(Long id);
    List<ScheduleSuggestVO> suggest(ScheduleSuggestDTO dto);
    List<CourseSchedule> teacherCourses(String teacherName, String semester);
}
