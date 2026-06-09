package com.example.classroom.mapper;

import com.example.classroom.dto.CourseAdjustQueryDTO;
import com.example.classroom.entity.CourseAdjustApply;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface CourseAdjustApplyMapper {
    CourseAdjustApply selectById(@Param("id") Long id);
    List<CourseAdjustApply> selectList(CourseAdjustQueryDTO query);
    int insert(CourseAdjustApply apply);
    int updateStatus(@Param("id") Long id, @Param("status") String status, @Param("auditOpinion") String auditOpinion);
    int applyScheduleChange(CourseAdjustApply apply);
    int countNewClassroomConflict(CourseAdjustApply apply);
    int countNewTeacherConflict(CourseAdjustApply apply);
    int countNewClassConflict(CourseAdjustApply apply);
}
