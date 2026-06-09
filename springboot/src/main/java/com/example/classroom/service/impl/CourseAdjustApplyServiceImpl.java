package com.example.classroom.service.impl;

import com.example.classroom.common.Constants;
import com.example.classroom.dto.CourseAdjustQueryDTO;
import com.example.classroom.entity.CourseAdjustApply;
import com.example.classroom.entity.CourseSchedule;
import com.example.classroom.exception.BusinessException;
import com.example.classroom.mapper.CourseAdjustApplyMapper;
import com.example.classroom.mapper.CourseScheduleMapper;
import com.example.classroom.service.CourseAdjustApplyService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CourseAdjustApplyServiceImpl implements CourseAdjustApplyService {
    private final CourseAdjustApplyMapper adjustMapper;
    private final CourseScheduleMapper scheduleMapper;

    public CourseAdjustApplyServiceImpl(CourseAdjustApplyMapper adjustMapper, CourseScheduleMapper scheduleMapper) {
        this.adjustMapper = adjustMapper;
        this.scheduleMapper = scheduleMapper;
    }

    @Override
    public List<CourseAdjustApply> list(CourseAdjustQueryDTO query) {
        return adjustMapper.selectList(query);
    }

    @Override
    @Transactional
    public void save(CourseAdjustApply apply) {
        CourseSchedule schedule = scheduleMapper.selectById(apply.getScheduleId());
        if (schedule == null) throw new BusinessException("原课程安排不存在");
        if (apply.getNewStartSection() > apply.getNewEndSection()) throw new BusinessException("开始节次不能大于结束节次");
        apply.setTeacherName(schedule.getTeacherName());
        apply.setStatus(Constants.APPLY_PENDING);
        adjustMapper.insert(apply);
    }

    @Override
    @Transactional
    public void audit(Long id, String status, String auditOpinion) {
        CourseAdjustApply apply = adjustMapper.selectById(id);
        if (apply == null) throw new BusinessException("调整申请不存在");
        if (Constants.APPLY_APPROVED.equals(status)) {
            if (adjustMapper.countNewClassroomConflict(apply) > 0) throw new BusinessException("新教室在该时间段已有课程安排");
            if (adjustMapper.countNewTeacherConflict(apply) > 0) throw new BusinessException("教师在新时间段已有课程安排");
            if (adjustMapper.countNewClassConflict(apply) > 0) throw new BusinessException("班级在新时间段已有课程安排");
            adjustMapper.applyScheduleChange(apply);
        }
        adjustMapper.updateStatus(id, status, auditOpinion);
    }
}
