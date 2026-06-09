package com.example.classroom.service.impl;

import com.example.classroom.dto.CourseScheduleQueryDTO;
import com.example.classroom.dto.ScheduleSuggestDTO;
import com.example.classroom.entity.Classroom;
import com.example.classroom.entity.ClassroomDevice;
import com.example.classroom.entity.CourseSchedule;
import com.example.classroom.exception.BusinessException;
import com.example.classroom.mapper.ClassroomMapper;
import com.example.classroom.mapper.CourseScheduleMapper;
import com.example.classroom.service.CourseScheduleService;
import com.example.classroom.vo.ScheduleSuggestVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class CourseScheduleServiceImpl implements CourseScheduleService {
    private final CourseScheduleMapper scheduleMapper;
    private final ClassroomMapper classroomMapper;

    public CourseScheduleServiceImpl(CourseScheduleMapper scheduleMapper, ClassroomMapper classroomMapper) {
        this.scheduleMapper = scheduleMapper;
        this.classroomMapper = classroomMapper;
    }

    @Override
    public List<CourseSchedule> list(CourseScheduleQueryDTO query) {
        return scheduleMapper.selectList(query);
    }

    @Override
    public CourseSchedule detail(Long id) {
        CourseSchedule schedule = scheduleMapper.selectById(id);
        if (schedule == null) {
            throw new BusinessException("课程安排不存在");
        }
        return schedule;
    }

    @Override
    @Transactional
    public void save(CourseSchedule schedule) {
        validateSchedule(schedule);
        scheduleMapper.insert(schedule);
    }

    @Override
    @Transactional
    public void update(CourseSchedule schedule) {
        validateSchedule(schedule);
        scheduleMapper.update(schedule);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        scheduleMapper.deleteById(id);
    }

    @Override
    public List<ScheduleSuggestVO> suggest(ScheduleSuggestDTO dto) {
        if (dto.getStartSection() > dto.getEndSection()) {
            throw new BusinessException("开始节次不能大于结束节次");
        }
        List<Classroom> candidates = classroomMapper.selectSuggestCandidates(dto);
        List<Long> occupiedIds = scheduleMapper.selectOccupiedClassroomIds(dto);
        List<ScheduleSuggestVO> result = new ArrayList<>();
        for (Classroom room : candidates) {
            if (occupiedIds.contains(room.getId())) {
                continue;
            }
            result.add(buildSuggestVO(room, dto));
        }
        result.sort(Comparator.comparing(ScheduleSuggestVO::getScore).reversed());
        return result;
    }

    @Override
    public List<CourseSchedule> teacherCourses(String teacherName, String semester) {
        return scheduleMapper.selectTeacherCourses(teacherName, semester);
    }

    private void validateSchedule(CourseSchedule schedule) {
        if (schedule.getStartSection() != null && schedule.getEndSection() != null && schedule.getStartSection() > schedule.getEndSection()) {
            throw new BusinessException("开始节次不能大于结束节次");
        }
        Classroom classroom = classroomMapper.selectById(schedule.getClassroomId());
        if (classroom == null) {
            throw new BusinessException("教室不存在");
        }
        if (!"正常".equals(classroom.getStatus())) {
            throw new BusinessException("该教室不是正常状态，不能排课");
        }
        if (scheduleMapper.countClassroomConflict(schedule) > 0) {
            throw new BusinessException("该教室在当前时间段已有课程安排");
        }
        if (scheduleMapper.countTeacherConflict(schedule) > 0) {
            throw new BusinessException("该教师在当前时间段已有课程安排");
        }
        if (scheduleMapper.countClassConflict(schedule) > 0) {
            throw new BusinessException("该班级在当前时间段已有课程安排");
        }
    }

    private ScheduleSuggestVO buildSuggestVO(Classroom room, ScheduleSuggestDTO dto) {
        int score = 0;
        List<String> reasons = new ArrayList<>();
        int gap = room.getCapacity() - dto.getStudentCount();
        if (gap >= 0 && gap <= 10) {
            score += 40;
            reasons.add("容量高度匹配");
        } else if (gap <= 30) {
            score += 32;
            reasons.add("容量较匹配");
        } else {
            score += 22;
            reasons.add("容量满足但富余较多");
        }
        ClassroomDevice device = room.getDevice();
        int deviceScore = 0;
        if (device != null) {
            if (Boolean.TRUE.equals(dto.getNeedBlackboard()) && Boolean.TRUE.equals(device.getHasBlackboard())) deviceScore += 8;
            if (Boolean.TRUE.equals(dto.getNeedMultimedia()) && Boolean.TRUE.equals(device.getHasMultimedia())) deviceScore += 10;
            if (Boolean.TRUE.equals(dto.getNeedProjector()) && Boolean.TRUE.equals(device.getHasProjector())) deviceScore += 6;
            if (Boolean.TRUE.equals(dto.getNeedAirConditioner()) && Boolean.TRUE.equals(device.getHasAirConditioner())) deviceScore += 6;
        }
        score += Math.min(30, deviceScore + 12);
        reasons.add("设备满足排课要求");
        if (dto.getBuildingName() != null && dto.getBuildingName().equals(room.getBuildingName())) {
            score += 20;
            reasons.add("教学楼匹配");
        } else {
            score += 10;
        }
        score += 10;
        reasons.add("当前时间段空闲");

        ScheduleSuggestVO vo = new ScheduleSuggestVO();
        vo.setClassroomId(room.getId());
        vo.setRoomNo(room.getRoomNo());
        vo.setBuildingName(room.getBuildingName());
        vo.setFloor(room.getFloor());
        vo.setCapacity(room.getCapacity());
        vo.setDeviceText(deviceText(device));
        vo.setScore(Math.min(score, 100));
        vo.setReason(String.join("，", reasons));
        return vo;
    }

    private String deviceText(ClassroomDevice device) {
        if (device == null) return "暂无设备信息";
        List<String> list = new ArrayList<>();
        if (Boolean.TRUE.equals(device.getHasBlackboard())) list.add("黑板");
        if (Boolean.TRUE.equals(device.getHasDeskChair())) list.add("桌椅");
        if (Boolean.TRUE.equals(device.getHasMultimedia())) list.add("多媒体");
        if (Boolean.TRUE.equals(device.getHasProjector())) list.add("投影");
        if (Boolean.TRUE.equals(device.getHasAirConditioner())) list.add("空调");
        return list.isEmpty() ? "暂无设备" : String.join("、", list);
    }
}
