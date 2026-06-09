package com.example.classroom.mapper;

import com.example.classroom.dto.CourseScheduleQueryDTO;
import com.example.classroom.dto.ScheduleSuggestDTO;
import com.example.classroom.entity.CourseSchedule;
import com.example.classroom.vo.UtilizationVO;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface CourseScheduleMapper {
    CourseSchedule selectById(@Param("id") Long id);
    List<CourseSchedule> selectList(CourseScheduleQueryDTO query);
    int insert(CourseSchedule schedule);
    int update(CourseSchedule schedule);
    int deleteById(@Param("id") Long id);

    int countClassroomConflict(CourseSchedule schedule);
    int countTeacherConflict(CourseSchedule schedule);
    int countClassConflict(CourseSchedule schedule);
    List<Long> selectOccupiedClassroomIds(ScheduleSuggestDTO dto);
    List<CourseSchedule> selectTeacherCourses(@Param("teacherName") String teacherName, @Param("semester") String semester);
    List<UtilizationVO> selectUtilization(@Param("semester") String semester, @Param("totalSections") Integer totalSections);
    int countCourse();
}
