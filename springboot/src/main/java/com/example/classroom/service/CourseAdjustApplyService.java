package com.example.classroom.service;

import com.example.classroom.dto.CourseAdjustQueryDTO;
import com.example.classroom.entity.CourseAdjustApply;
import java.util.List;

public interface CourseAdjustApplyService {
    List<CourseAdjustApply> list(CourseAdjustQueryDTO query);
    void save(CourseAdjustApply apply);
    void audit(Long id, String status, String auditOpinion);
}
